/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.dtaxintegration.session;

import com.dimata.dtaxintegration.entity.inquery.BphtbIprotax;
import com.dimata.dtaxintegration.entity.inquery.Payment;
import com.dimata.dtaxintegration.entity.laporan.LaporanPayment;
import com.dimata.dtaxintegration.entity.payment.PaymentBphtbIprotax;
import com.dimata.dtaxintegration.entity.payment.PstPaymentBphtbIprotaxold;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.db.DBHandler;
import com.dimata.qdep.db.DBResultSet;
import com.dimata.webclient.AppSetting;
import com.dimata.webclient.EchoLaporanPaymentDetail;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

/**
 *
 * @author Asus
 */
public class updateStatusDoc {
    public void inputPaymentBphtbIprotax(String dateLaporan, String noID) {
        DTaxIntegrationManagerPaymentBphtb dtaxPaymentManager = new DTaxIntegrationManagerPaymentBphtb();
        try {
            try {
            Vector<Payment> vPaymentBphtb = new Vector();
            EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
            Date newDay = new Date();
            LaporanPayment laporanPayment = new LaporanPayment();
            laporanPayment.setsUser(AppSetting.USERNAME_BPHTB);
            laporanPayment.setsPassword(AppSetting.PWD_BPHTB);
            laporanPayment.setsInstansi(AppSetting.INSTANSI_BPHTB);
            laporanPayment.setsNoId("" + noID);
            laporanPayment.setsDate("" + dateLaporan);
            vPaymentBphtb = echoLaporan.getListPaymentDetailIprotax(laporanPayment);
            if (vPaymentBphtb.size() > 0)
                for (int i = 0; i < vPaymentBphtb.size(); i++) {
                    try {
                        Payment payment = vPaymentBphtb.get(i);
                        PaymentBphtbIprotax paymentBphtb = new PaymentBphtbIprotax();
                        String nop = payment.getNoId();
                        BphtbIprotax bphtbIprotax = PstPaymentBphtbIprotaxold.checkNOp(nop, payment.getTahun());
                        paymentBphtb.setKdProvinsi(bphtbIprotax.getKdPropinsi());
                        paymentBphtb.setKdDati2(bphtbIprotax.getKdDati2());
                        paymentBphtb.setThbBphtb(bphtbIprotax.getThnBphtb());
                        paymentBphtb.setBlnBphtb(bphtbIprotax.getBlnBphtb());
                        paymentBphtb.setTglBphtb(bphtbIprotax.getTglBphtb());
                        paymentBphtb.setNoUrutBphtb(bphtbIprotax.getNoUrutBphtb());
                        paymentBphtb.setIndeksBphtb(bphtbIprotax.getIndeksBphtb());
                        paymentBphtb.setKdPejabat(bphtbIprotax.getKdPejabat());
                        paymentBphtb.setKdBankTunggal("00");
                        paymentBphtb.setKdBankPersepsi("00");
                        paymentBphtb.setTglPembayaranReal(bphtbIprotax.getTglBayar());
                        if (!payment.getTagihan().equals("")){
                            paymentBphtb.setBphtbSdhBayar(Math.abs(Double.valueOf(payment.getTagihan()).doubleValue())); 
                        }
                        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX");
                        String dateStringTransaksi = "" + payment.getTglTx();
                        try {
                          Date transaksiDate = formatter.parse(dateStringTransaksi);
                          paymentBphtb.setTglPembayaran(transaksiDate);
                        } catch (Exception e) {
                          SimpleDateFormat formatter1 = new SimpleDateFormat("yyyy-MM-dd");
                          Date transaksiDate = formatter1.parse(dateStringTransaksi);
                          paymentBphtb.setTglPembayaran(transaksiDate);
                          e.printStackTrace();
                        } 
                        paymentBphtb.setNoTransBayar(payment.getId());
                        paymentBphtb.setNamaWP(bphtbIprotax.getNama());
                        if (!bphtbIprotax.getJumTagihan().equals("")){
                            paymentBphtb.setBphtbKurangBayar(Math.abs(Double.valueOf(bphtbIprotax.getJumTagihan()).doubleValue() - paymentBphtb.getBphtbSdhBayar())); 
                        }
                        paymentBphtb.setKdKecamatanOp(bphtbIprotax.getKdKecamatanOp());
                        paymentBphtb.setKdKelurahanOp(bphtbIprotax.getKdKelurahanOp());
                        paymentBphtb.setKdBlokOp(bphtbIprotax.getKdBlokOp());
                        paymentBphtb.setNoUrutOp(bphtbIprotax.getNoUrutOp());
                        paymentBphtb.setKdJnsOp(bphtbIprotax.getKdJenisOp());
                        paymentBphtb.setKdTp("05");
                        paymentBphtb.setUserBankRekam(payment.getKdUser());
                        paymentBphtb.setNmPenyetor(payment.getNama());
                        paymentBphtb.setKdSumberData("0");
                        paymentBphtb.setNoTransaksiBayar(payment.getId());
                        paymentBphtb.setNoTransaksiBayarBank(payment.getId());
                        paymentBphtb.setStatus(Integer.parseInt(payment.getStsReversal()));
                        boolean cekHistory = SessSimpatda.checkPaymentBphtb(payment.getId());
                        if (payment.getStsReversal().equals("1")) {
                            System.err.println("Riversal");
                        } else if (cekHistory == false) {
                            System.err.println("Update Status");
                            String whereUpdate = "KD_PROPINSI = '" + bphtbIprotax.getKdPropinsi() + "' AND  KD_DATI2 = '" + bphtbIprotax.getKdDati2() + "' AND THN_BPHTB = '" + bphtbIprotax.getThnBphtb() + "' " + " AND BLN_BPHTB = '" + bphtbIprotax.getBlnBphtb() + "'  AND TGL_BPHTB = '" + bphtbIprotax.getTglBphtb() + "' " + " AND NO_URUT_BPHTB = '" + bphtbIprotax.getNoUrutBphtb() + "' AND INDEKS_BPHTB = '" + bphtbIprotax.getIndeksBphtb() + "'";
                            
                            String sqlTelitiSSB = " UPDATE IPROTAXBPHTB.DAFTAR_TELITI_SSB SET STATUS_DOKUMEN = '8' WHERE " + whereUpdate;
                            System.out.println(sqlTelitiSSB);
                            try {
                                int iResult = DBHandler.execUpdate(sqlTelitiSSB);
                            } catch (DBException e) {
                                System.out.println(sqlTelitiSSB);
                                //e.printStackTrace();
                            } 
                        } 
                    } catch (Exception ex) {
                        System.out.print("Tidak bisa proses input payment");
                        DTaxIntegrationManagerPaymentBphtb.erorStatus = dtaxPaymentManager.getErorStatus() + "<br> Tidak dapat menarik data pembayaran : " + ex.toString();
                    } 
                }  
            } catch (Exception e) {
                System.out.println("inputPaymentBphtb :" + e);
                DTaxIntegrationManagerPaymentBphtb.erorStatus = dtaxPaymentManager.getErorStatus() + "<br> Tidak dapat menarik data pembayaran : " + e.toString();
            } 
        } catch (Exception e) {
            System.out.println("inputPaymentBphtb :" + e);
            DTaxIntegrationManagerPaymentBphtb.erorStatus = dtaxPaymentManager.getErorStatus() + "<br> Tidak dapat menarik data pembayaran : " + e.toString();
        } 
        System.out.println("Update");
    }
}

