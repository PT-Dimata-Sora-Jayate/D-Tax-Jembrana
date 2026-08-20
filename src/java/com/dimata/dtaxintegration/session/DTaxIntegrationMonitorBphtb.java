    package com.dimata.dtaxintegration.session;

import com.dimata.dtaxintegration.entity.inquery.BphtbIprotax;
import com.dimata.dtaxintegration.entity.inquery.Payment;
import com.dimata.dtaxintegration.entity.laporan.LaporanPayment;
import com.dimata.dtaxintegration.entity.loghistory.LogHistoryTransaksi;
import com.dimata.dtaxintegration.entity.loghistory.PstLogHistoryTransaksi;
import com.dimata.dtaxintegration.entity.payment.PaymentBphtbIprotax;
import com.dimata.dtaxintegration.entity.payment.PstPaymentBphtbIprotax;
import com.dimata.dtaxintegration.entity.tagihan.CreateFile;
import com.dimata.dtaxintegration.entity.tagihan.FileSent;
import com.dimata.dtaxintegration.entity.tagihan.TagihanInsert;
import com.dimata.dtaxintegration.session.bphtb.SessSimpatdaBphtb;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.db.DBHandler;
import com.dimata.util.Formater;
import com.dimata.webclient.AppSetting;
import com.dimata.webclient.EchoLaporanPaymentDetail;
import com.dimata.webclient.EchoTagihanInsert;
import com.dimata.webclient.UploadFile;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;
import javax.xml.soap.SOAPConnection;
import javax.xml.soap.SOAPConnectionFactory;
import javax.xml.soap.SOAPMessage;
import org.apache.commons.lang.StringUtils;

public class DTaxIntegrationMonitorBphtb {
   public void inputPaymentBphtbIprotax(String dateLaporan, String noID) {
      DTaxIntegrationManagerPaymentBphtb dtaxPaymentManager = new DTaxIntegrationManagerPaymentBphtb();

      try {
         try {
            new Vector();
            EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
            new Date();
            LaporanPayment laporanPayment = new LaporanPayment();
            laporanPayment.setsUser(AppSetting.USERNAME_BPHTB);
            laporanPayment.setsPassword(AppSetting.PWD_BPHTB);
            laporanPayment.setsInstansi(AppSetting.INSTANSI_BPHTB);
            laporanPayment.setsNoId("" + noID);
            laporanPayment.setsDate("" + dateLaporan);
            Vector vPaymentBphtb = echoLaporan.getListPaymentDetailIprotax(laporanPayment);
            if (vPaymentBphtb.size() > 0) {
               for(int i = 0; i < vPaymentBphtb.size(); ++i) {
                  try {
                     Payment payment = (Payment)vPaymentBphtb.get(i);
                     PaymentBphtbIprotax paymentBphtb = new PaymentBphtbIprotax();
                     String nop = payment.getNoId();
                     System.out.println(nop);

                     try {
                        BphtbIprotax bphtbIprotax = PstPaymentBphtbIprotax.checkNOp(nop, payment.getTahun());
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

                        try {
                           paymentBphtb.setTglPembayaranReal(bphtbIprotax.getTglBayar());
                        } catch (Exception var29) {
                        }

                        if (!payment.getTagihan().equals("")) {
                           paymentBphtb.setBphtbSdhBayar(Math.abs(Double.valueOf(payment.getTagihan())));
                        }

                        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX");
                        String dateStringTransaksi = "" + payment.getTglTx();

                        try {
                           Date transaksiDate = formatter.parse(dateStringTransaksi);
                           paymentBphtb.setTglPembayaran(transaksiDate);
                        } catch (Exception var28) {
                           SimpleDateFormat formatter1 = new SimpleDateFormat("yyyy-MM-dd");
                           Date transaksiDate = formatter1.parse(dateStringTransaksi);
                           paymentBphtb.setTglPembayaran(transaksiDate);
                           var28.printStackTrace();
                        }

                        paymentBphtb.setNoTransBayar(payment.getId());
                        paymentBphtb.setNamaWP(bphtbIprotax.getNama());
                        if (!bphtbIprotax.getJumTagihan().equals("")) {
                           paymentBphtb.setBphtbKurangBayar(Math.abs(Double.valueOf(bphtbIprotax.getJumTagihan()) - paymentBphtb.getBphtbSdhBayar()));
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
                        boolean cekHistory = SessSimpatdaBphtb.checkPaymentBphtb(payment.getId());
                        if (payment.getStsReversal().equals("1")) {
                           if (paymentBphtb.getBphtbSdhBayar() > 0.0D) {
                              boolean cekHistoryReversal = SessSimpatda.checkPaymentBphtbReversal(payment.getId());
                              if (cekHistoryReversal) {
                                 throw new RuntimeException("Uncompilable source code - Erroneous sym type: com.dimata.dtaxintegration.session.SessSimpatda.DeleteDataPembayaranBPHTB");
                              }
                           }
                        } else if (cekHistory) {
                           long oid = PstPaymentBphtbIprotax.insertExc(paymentBphtb);
                           String whereUpdate = "KD_PROPINSI = '" + bphtbIprotax.getKdPropinsi() + "' AND KD_DATI2 = '" + bphtbIprotax.getKdDati2() + "' AND THN_BPHTB = '" + bphtbIprotax.getThnBphtb() + "' AND BLN_BPHTB = '" + bphtbIprotax.getBlnBphtb() + "' AND TGL_BPHTB = '" + bphtbIprotax.getTglBphtb() + "' AND NO_URUT_BPHTB = '" + bphtbIprotax.getNoUrutBphtb() + "' AND INDEKS_BPHTB = '" + bphtbIprotax.getIndeksBphtb() + "'";
                           String sql = " UPDATE IPROTAXBPHTB.DAT_SSPD SET KD_BANK_TUNGGAL = '00', KD_BANK_PERSEPSI = '00', NO_TRANS_BAYAR = '" + payment.getId() + "', TGL_BAYAR_SSB_WP = TO_DATE('" + Formater.formatDate(paymentBphtb.getTglPembayaran(), "yyyy-MM-dd") + "','YYYY-MM-DD') WHERE " + whereUpdate;

                           try {
                              int var17 = DBHandler.execUpdate(sql);
                           } catch (DBException var27) {
                              System.out.println("err update DAT_SSPD bphtb => " + var27.getMessage());
                           }

                           String noTrsByrSql = " UPDATE IPROTAXBPHTB.DAT_BPHTB SET NO_TRANS_BAYAR = '" + payment.getId() + "' WHERE " + whereUpdate;

                           try {
                              int var21 = DBHandler.execUpdate(noTrsByrSql);
                           } catch (DBException var26) {
                              System.out.println("err update DAT_SSPD bphtb => " + var26.getMessage());
                           }

                           String sqlTelitiSSB = " UPDATE IPROTAXBPHTB.DAFTAR_TELITI_SSPD SET STATUS_DOKUMEN = '8' WHERE " + whereUpdate;

                           try {
                              int var22 = DBHandler.execUpdate(sqlTelitiSSB);
                           } catch (DBException var25) {
                              System.out.println("err update DAFTAR_TELITI_SSPD bphtb => " + var25.getMessage());
                           }

                           String sqlOpSspd = " UPDATE IPROTAXBPHTB.DAT_OP_SSPD SET NO_TRANSAKSI = '" + payment.getNoId() + "' WHERE " + whereUpdate;

                           try {
                              int var23 = DBHandler.execUpdate(sqlOpSspd);
                           } catch (DBException var24) {
                              System.out.println("err update DAT_OP_SSPD bphtb => " + var24.getMessage());
                           }
                        }
                     } catch (Exception var30) {
                        System.out.println(var30.toString());
                     }
                  } catch (Exception var31) {
                     System.out.print("Tidak bisa proses input payment");
                     DTaxIntegrationManagerPaymentBphtb.erorStatus = dtaxPaymentManager.getErorStatus() + "<br> Tidak dapat menarik data pembayaran : " + var31.toString();
                  }
               }
            }
         } catch (Exception var32) {
            System.out.println("inputPaymentBphtb :" + var32);
            DTaxIntegrationManagerPaymentBphtb.erorStatus = dtaxPaymentManager.getErorStatus() + "<br> Tidak dapat menarik data pembayaran : " + var32.toString();
         }
      } catch (Exception var33) {
         System.out.println("inputPaymentBphtb :" + var33);
         DTaxIntegrationManagerPaymentBphtb.erorStatus = dtaxPaymentManager.getErorStatus() + "<br> Tidak dapat menarik data pembayaran : " + var33.toString();
      }

   }

   public String actionBPHTB(FileSent fileSent) {
      String resp_status = new String();
      new String();
      new DTaxManagerBphtb();
      String statusProses = "";

      try {
         ByteArrayOutputStream out = new ByteArrayOutputStream();
         SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
         SOAPConnection soapConnection = soapConnectionFactory.createConnection();
         String url = AppSetting.IP_BANK_BPD;
         String patchFileUpload = "";
         String patchFileUploadZip = "";

         try {
            new CreateFile();
            if (AppSetting.TYPE_APP_BACKOFFICE == 1) {
               patchFileUpload = sentBphtbIprotax(fileSent);
            } else {
               patchFileUpload = CreateFile.sentPbb(fileSent);
            }

            if (!DTaxManagerBphtb.running) {
               resp_status = "Stop";
               return resp_status;
            }

            statusProses = " / Proses ZIP File on Location " + fileSent.getLocation();
            DTaxManagerBphtb.statusProses = statusProses;
            patchFileUploadZip = CreateFile.zipFile(new File(patchFileUpload), fileSent, 1);
         } catch (Exception var16) {
            System.out.println(var16.getMessage());
            var16.printStackTrace();
         }

         if (!DTaxManagerBphtb.running) {
            resp_status = "Stop";
            return resp_status;
         }

         DTaxManagerBphtb.statusProses = DTaxManagerBphtb.statusProses + "<br> / Proses Transfer File to BPD Jangan di STOP!";
         int retryCount = 0;
         int maxRetry = 3;
         boolean success = true;

         do {
            try {
               ++retryCount;
               DTaxManagerBphtb.statusProses = DTaxManagerBphtb.statusProses + "<br> / Proses Transfer File Percobaan " + retryCount + " dari " + maxRetry + " Percobaan";
               success = true;
               SOAPMessage soapResponse = soapConnection.call(UploadFile.createSOAPRequest(fileSent, patchFileUploadZip), url);
               soapResponse.writeTo(System.out);
               soapResponse.writeTo(out);
               String raw_respon = new String(out.toByteArray());
               System.out.println("SOAP Respon = " + raw_respon);
               String resp_code = StringUtils.substringBetween(raw_respon, "<code>", "</code>");
               resp_status = StringUtils.substringBetween(raw_respon, "<message>", "</message>");
               System.out.println("=============================================");
               System.out.println("GET STATUS");
               System.out.println("Respone Code = " + resp_code);
               System.out.println("Berhasil  " + resp_status);
               System.out.println("=============================================");
               DTaxManagerPbb.resStatus = resp_code;
               if (resp_code.equals("00")) {
                  DTaxManagerBphtb.statusProses = DTaxManagerBphtb.statusProses + "<br> / Proses pengiriman Berhasil ";
                  success = true;
               } else if (resp_code.equals("03")) {
                  DTaxManagerBphtb.statusProses = DTaxManagerBphtb.statusProses + "<br> / Proses pengiriman Gagal ";
               } else if (resp_code.equals("05")) {
                  DTaxManagerBphtb.statusProses = DTaxManagerBphtb.statusProses + "<br> / Format atau nama file tidak cocok ";
                  success = true;
               } else if (resp_code.equals("01")) {
                  DTaxManagerBphtb.statusProses = DTaxManagerBphtb.statusProses + "<br> / Tidak memiliki wewenang akses ";
                  success = true;
               } else if (resp_code.equals("06")) {
                  DTaxManagerBphtb.statusProses = DTaxManagerBphtb.statusProses + "<br> / Tidak diijinkan mengupload data pada jam operasional bank";
                  success = true;
               } else {
                  success = false;
                  if (retryCount < maxRetry) {
                     DTaxManagerBphtb.statusProses = DTaxManagerBphtb.statusProses + "<br>Gagal Kirim, Tidak ada Respon dari server, Mencoba ulang dalam 5 Menit";
                  } else {
                     DTaxManagerBphtb.statusProses = DTaxManagerBphtb.statusProses + "<br>Gagal Kirim, Tidak ada Respon dari server";
                  }

                  Thread.sleep(60000L);
               }

               DTaxManagerBphtb.resStatus = resp_code;
            } catch (Exception var17) {
               success = false;
               if (retryCount < maxRetry) {
                  DTaxManagerBphtb.statusProses = DTaxManagerBphtb.statusProses + "<br>Gagal Kirim";
                  DTaxManagerBphtb.statusProses = DTaxManagerBphtb.statusProses + "<br>Error Message : ";
                  DTaxManagerBphtb.statusProses = DTaxManagerBphtb.statusProses + "<br> Tidak terkoneksi ke BPD Payment";
                  DTaxManagerBphtb.statusProses = DTaxManagerBphtb.statusProses + "<br> Mencoba ulang dalam 5 Menit";
               } else {
                  DTaxManagerBphtb.statusProses = DTaxManagerBphtb.statusProses + "<br>Gagal Kirim";
                  DTaxManagerBphtb.statusProses = DTaxManagerBphtb.statusProses + "<br>Error Message : ";
                  DTaxManagerBphtb.statusProses = DTaxManagerBphtb.statusProses + "<br> Tidak terkoneksi ke BPD Payment";
               }

               Thread.sleep(60000L);
            }
         } while(retryCount < maxRetry && !success);
      } catch (Exception var18) {
         var18.printStackTrace();
         DTaxManagerBphtb.statusProses = DTaxManagerBphtb.statusProses + "<br>Gagal Kirim";
      }

      return resp_status;
   }

   public static String sentBphtbIprotax(FileSent fileSent) {
      PrintWriter pw = null;
      String patchFle = "";
      String var3 = "";

      try {
         Date dateNow = new Date();
         String strYear = String.valueOf(dateNow.getYear() + 1900);
         String strMonth = String.valueOf(dateNow.getMonth() + 1);
         String strDate = String.valueOf(dateNow.getDate());
         patchFle = fileSent.getLocation() + System.getProperty("file.separator") + fileSent.getFileName() + ".txt";
         pw = new PrintWriter(patchFle);
      } catch (FileNotFoundException var14) {
      }

      try {
         String whereDelete = "" + PstLogHistoryTransaksi.fieldNames[1] + "='" + AppSetting.INSTANSI_BPHTB + "'";
         SessSimpatda.deleteExc(whereDelete);
         new Vector();
         int count = SessSimpatda.countBPHTB(" WHERE THN_BPHTB = 2026");
         DTaxManagerBphtb.countTotal = count;
         Vector vSimpatda = SessSimpatda.getListBphtbThread(" WHERE THN_BPHTB = 2026");
         pw.print("NO_ID\t");
         pw.print("NAMA\t");
         pw.print("JUM_TAGIHAN\t");
         pw.print("INSTANSI_ID\t");
         pw.print("sNoId\t");
         pw.print("NO_SERTIFIKAT\t");
         pw.print("LUAS_BUMI\t");
         pw.print("LUAS_BANGUNAN\t");
         pw.print("PPAT\t");
         pw.print("Terbilang\t");
         pw.println();
         System.out.println("Size Vsimpatda = "+vSimpatda.size());
         if (vSimpatda.size() > 0) {
            for(int i = 0; i < vSimpatda.size(); ++i) {
               BphtbIprotax bphtb = (BphtbIprotax)vSimpatda.get(i);
               if (!DTaxManagerBphtb.running) {
                  return patchFle;
               }

               pw.print(bphtb.getNoId() + "\t");
               pw.print(bphtb.getNama() + "\t");
               pw.print(bphtb.getJumTagihan() + "\t");
               pw.print(AppSetting.INSTANSI_BPHTB + "\t");
               pw.print(bphtb.getsNoId() + "\t");
               pw.print(bphtb.getNoSertifikat() + "\t");
               pw.print(bphtb.getLuasBumi() + "\t");
               pw.print(bphtb.getLuasBangunan() + "\t");
               pw.print(bphtb.getPpat() + "\t");
               if (!bphtb.getJumTagihan().equals("")) {
                  double total = Double.valueOf(bphtb.getJumTagihan());
                  long mylong = (long)total;
                  ConvertAngkaToHuruf convert = new ConvertAngkaToHuruf(mylong);
                  bphtb.setTerbilang(convert.getText() + " rupiah ");
                  pw.print(bphtb.getTerbilang() + "\t");
               } else {
                  pw.print(bphtb.getTerbilang() + "\t");
               }

               pw.println();
               ++DTaxManagerBphtb.count;
            }
         }
      } catch (Exception var15) {
         System.out.println("ini eornya" + var15);
      }

      pw.flush();
      return patchFle;
   }

   public void prosesBphtbIprotax(String var) {
      String[] splits = var.split(",");
      int count = 0;
      String idTagihan = "";
      String tahun = "";
      String bulan = "";
      String[] var7 = splits;
      int var8 = splits.length;

      for(int var9 = 0; var9 < var8; ++var9) {
         String asset = var7[var9];
         if (asset != "") {
            String[] splitsDua = asset.split(";");
            String[] var12 = splitsDua;
            int var13 = splitsDua.length;

            for(int var14 = 0; var14 < var13; ++var14) {
               String value = var12[var14];
               ++count;
               if (count == 1) {
                  idTagihan = value;
               }

               if (count == 2) {
                  String whereSent = " WHERE NO_ID='" + idTagihan + "' AND SNOID='" + value + "'";
                  this.sentBphtbIprotax(whereSent);
                  count = 0;
               }
            }
         }
      }

   }

   public void sentBphtbIprotax(String where) {
      try {
         try {
            new Vector();
            Vector vSimpatda = SessSimpatda.getListBphtbIprotax(where);
            EchoTagihanInsert echo = new EchoTagihanInsert();
            if (vSimpatda.size() > 0) {
               for(int i = 0; i < vSimpatda.size(); ++i) {
                  BphtbIprotax bphtb = (BphtbIprotax)vSimpatda.get(i);
                  TagihanInsert tagihanInsert = new TagihanInsert();
                  tagihanInsert.setsUser(AppSetting.USERNAME_BPHTB);
                  tagihanInsert.setSPassword(AppSetting.PWD_BPHTB);
                  tagihanInsert.setSNoId("" + bphtb.getNoId());
                  tagihanInsert.setSNama("" + bphtb.getNama());
                  tagihanInsert.setJumTagihan(Double.valueOf(bphtb.getJumTagihan()));
                  tagihanInsert.setSInstansi(AppSetting.INSTANSI_BPHTB);
                  tagihanInsert.setSKet_1("" + bphtb.getsNoId());
                  tagihanInsert.setSKet_2("" + bphtb.getNoSertifikat());
                  tagihanInsert.setSKet_3("" + bphtb.getLuasBumi());
                  tagihanInsert.setSKet_4("" + bphtb.getLuasBangunan());
                  tagihanInsert.setSKet_5("" + bphtb.getPpat());
                  if (!bphtb.getJumTagihan().equals("")) {
                     double total = Double.valueOf(bphtb.getJumTagihan());
                     long mylong = (long)total;
                     ConvertAngkaToHuruf convert = new ConvertAngkaToHuruf(mylong);
                     bphtb.setTerbilang(convert.getText());
                     tagihanInsert.setSKet_6("" + bphtb.getTerbilang());
                  } else {
                     tagihanInsert.setSKet_6("" + bphtb.getTerbilang());
                  }

                  tagihanInsert.setSKet_7("");
                  tagihanInsert.setSKet_8("");
                  tagihanInsert.setSKet_9("");
                  tagihanInsert.setSKet_10("");
                  tagihanInsert.setSKet_11("");
                  tagihanInsert.setSKet_12("");
                  tagihanInsert.setSKet_13("");
                  String resp_code = "";
                  boolean cekHistory = false;
                  if (!cekHistory) {
                     resp_code = echo.action(tagihanInsert);
                     DTaxIntegrationMonitor.massage = "Insert ID " + bphtb.getNoId() + " Proses : " + resp_code;
                     if (resp_code.equals("00")) {
                        DTaxManagerBphtb dTaxManagerBphtbx = new DTaxManagerBphtb();
                        if (dTaxManagerBphtbx.getStatusAutoUpload().length() > 0) {
                           DTaxManagerBphtb.statusAutoUpload = dTaxManagerBphtbx.getStatusAutoUpload() + " Upload berhasil<br><br>";
                        }

                        LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                        logHistory.setId(bphtb.getNoId());
                        logHistory.setNama(bphtb.getNama());
                        if (!bphtb.getJumTagihan().equals("")) {
                           logHistory.setJumlahPajak(Double.valueOf(bphtb.getJumTagihan()));
                        } else {
                           logHistory.setJumlahPajak(0.0D);
                        }

                        logHistory.setTahun("");
                        logHistory.setBulan("");
                        logHistory.setInstansi(bphtb.getInstansi());
                        logHistory.setDenda(0.0D);
                        long var17 = PstLogHistoryTransaksi.insertExc(logHistory);
                     }
                  }
               }
            }
         } catch (Exception var13) {
            System.out.println("Err Sent CDR :" + var13);
         }
      } catch (Exception var14) {
         System.out.println("Err Err Sent CDR :" + var14);
      }

   }
}
    