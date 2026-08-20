package com.dimata.dtaxintegration.session;

import com.dimata.dtaxintegration.entity.bi.PajakTypeDetail;
import com.dimata.dtaxintegration.entity.bi.PstPajakTypeDetail;
import com.dimata.dtaxintegration.entity.bi.SearchDataPajak;
import com.dimata.dtaxintegration.entity.inquery.Bphtb;
import com.dimata.dtaxintegration.entity.inquery.BphtbIprotax;
import com.dimata.dtaxintegration.entity.inquery.Payment;
import com.dimata.dtaxintegration.entity.inquery.Pbb;
import com.dimata.dtaxintegration.entity.inquery.PbbIprotax;
import com.dimata.dtaxintegration.entity.inquery.PstPbbIprotax;
import com.dimata.dtaxintegration.entity.inquery.Retribusi;
import com.dimata.dtaxintegration.entity.inquery.Simpatda;
import com.dimata.dtaxintegration.entity.laporan.LaporanPayment;
import com.dimata.dtaxintegration.entity.loghistory.LogHistoryTransaksi;
import com.dimata.dtaxintegration.entity.loghistory.PstLogHistoryTransaksi;
import com.dimata.dtaxintegration.entity.payment.PaymentBphtb;
import com.dimata.dtaxintegration.entity.payment.PaymentBphtbIprotax;
import com.dimata.dtaxintegration.entity.payment.PaymentPbb;
import com.dimata.dtaxintegration.entity.payment.PaymentPbbIprotax;
import com.dimata.dtaxintegration.entity.payment.PaymentPhr;
import com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PaymentPhrforPhrH;
import com.dimata.dtaxintegration.entity.payment.PaymentRetribusi;
import com.dimata.dtaxintegration.entity.payment.PstPaymentBphtb;
import com.dimata.dtaxintegration.entity.payment.PstPaymentBphtbIprotax;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPbb;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPbbHistory;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPbbIprotax;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrAll;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforPhrH;
import com.dimata.dtaxintegration.entity.payment.PstPaymentRetribusi;
import com.dimata.dtaxintegration.entity.tagihan.TagihanDelete;
import com.dimata.dtaxintegration.entity.tagihan.TagihanInsert;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.db.DBHandler;
import com.dimata.qdep.form.FRMHandler;
import com.dimata.util.Formater;
import com.dimata.webclient.AppSetting;
import com.dimata.webclient.EchoLaporanPaymentDetail;
import com.dimata.webclient.EchoLaporanPaymentDetailSetelahNoBukti;
import com.dimata.webclient.EchoTagihanDeleteById;
import com.dimata.webclient.EchoTagihanInsert;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

public class DTaxIntegrationMonitor implements Runnable {
   private boolean updateFinish = false;
   private long sleepTimeMinute = 3600L;
   public static String massage = "";
   private static String logErorPosting = "";

   public static String getLogErorPosting() {
      return logErorPosting;
   }

   public static void setLogErorPosting(String aLogErorPosting) {
      logErorPosting = aLogErorPosting;
   }

   public void run() {
      System.out.println("start .... ");

      while(DTaxIntegrationManager.running) {
         try {
            Date newDay = new Date();
            String startDate = Formater.formatDate(newDay, "yyyy-MM-dd");
            switch(AppSetting.TYPE_APP_BACKOFFICE) {
            case 3:
               this.inputPaymentPHRforOpenPHR(startDate, "");
               break;
            case 4:
               this.inputPaymentPHRforPhrH(startDate, "");
               break;
            default:
               this.inputPaymentPHR(startDate, "");
            }

            Thread.sleep(120000L);
         } catch (Exception var3) {
            System.out.println("Interrupted " + var3);
         }
      }

      System.out.println("stop .... ");
   }

   public void prosesSimpatda(String var) {
      String[] splits = var.split(",");
      int count = 0;
      String idTagihan = "";
      String tahun = "";
      String bulan = "";
      String jumlah = "";
      String idkey = "";
      String[] var9 = splits;
      int var10 = splits.length;

      for(int var11 = 0; var11 < var10; ++var11) {
         String asset = var9[var11];
         if (asset != "") {
            String[] splitsDua = asset.split(";");
            String[] var14 = splitsDua;
            int var15 = splitsDua.length;

            for(int var16 = 0; var16 < var15; ++var16) {
               String value = var14[var16];
               ++count;
               if (count == 1) {
                  idTagihan = value;
               }

               if (count == 2) {
                  tahun = value;
               }

               if (count == 3) {
                  bulan = value;
               }

               if (count == 4) {
                  idkey = value;
               }

               if (count == 5) {
                  String whereSent = " WHERE ID='" + idTagihan + "' AND MASA_PAJAK='" + bulan + "' AND TAHUN_PAJAK='" + tahun + "' AND JUMLAH='" + value + "' AND ID_KEY='" + idkey + "'";
                  this.sentSimpatda(whereSent);
                  count = 0;
               }
            }
         }
      }

   }

   public synchronized void prosesSimpatdaOpenPhr(String var) {
      String[] splits = var.split(",");
      int count = 0;
      String idTagihan = "";
      String tahun = "";
      String bulan = "";
      String jumlah = "";
      String idkey = "";
      String[] var9 = splits;
      int var10 = splits.length;

      for(int var11 = 0; var11 < var10; ++var11) {
         String asset = var9[var11];
         if (asset != "") {
            String[] splitsDua = asset.split(";");
            String[] var14 = splitsDua;
            int var15 = splitsDua.length;

            for(int var16 = 0; var16 < var15; ++var16) {
               String value = var14[var16];
               ++count;
               if (count == 1) {
                  idTagihan = value;
               }

               if (count == 2) {
                  ;
               }

               if (count == 3) {
                  ;
               }

               if (count == 4) {
                  ;
               }

               if (count == 5) {
                  String whereSent = " WHERE sNoId='" + idTagihan + "'";
                  this.sentSimpatdaOpenPhr(whereSent);
                  count = 0;
               }
            }
         }
      }

   }

   public synchronized void prosesSimpatdaPhrH(String var) {
      String[] splits = var.split(",");
      int count = 0;
      String idTagihan = "";
      String tahun = "";
      String bulan = "";
      String jumlah = "";
      String idkey = "";
      String[] var9 = splits;
      int var10 = splits.length;

      for(int var11 = 0; var11 < var10; ++var11) {
         String asset = var9[var11];
         if (asset != "") {
            String[] splitsDua = asset.split(";");
            String[] var14 = splitsDua;
            int var15 = splitsDua.length;

            for(int var16 = 0; var16 < var15; ++var16) {
               String value = var14[var16];
               ++count;
               if (count == 1) {
                  idTagihan = value;
               }

               if (count == 2) {
                  ;
               }

               if (count == 3) {
                  ;
               }

               if (count == 4) {
                  ;
               }

               if (count == 5) {
                  String whereSent = " WHERE kode_id='" + idTagihan + "'";
                  this.sentSimpatdaPhrH(whereSent);
                  count = 0;
               }
            }
         }
      }

   }

   public void sentSimpatda(String where) {
      try {
         try {
            new Vector();
            Vector vSimpatda = SessSimpatda.getListSimpatda(where);
            EchoTagihanInsert echo = new EchoTagihanInsert();
            if (vSimpatda.size() > 0) {
               for(int i = 0; i < vSimpatda.size(); ++i) {
                  Simpatda simpatda = (Simpatda)vSimpatda.get(i);
                  TagihanInsert tagihanInsert = new TagihanInsert();
                  tagihanInsert.setsUser(AppSetting.USERNAME_PHR);
                  tagihanInsert.setSPassword(AppSetting.PWD_PHR);
                  tagihanInsert.setSNoId("" + simpatda.getId());
                  tagihanInsert.setSNama("" + simpatda.getNamaSimpatda());
                  tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                  tagihanInsert.setSInstansi(AppSetting.INSTANSI_PHR);
                  tagihanInsert.setSKet_1("" + simpatda.getAlamat());
                  tagihanInsert.setSKet_2("" + simpatda.getBulanSimpatda());
                  tagihanInsert.setSKet_3("" + simpatda.getTahunSimpatda());
                  tagihanInsert.setSKet_4("" + simpatda.getPokok());
                  tagihanInsert.setSKet_5("" + simpatda.getDenda());
                  tagihanInsert.setSKet_6("" + simpatda.getNoSspdSimpatda());
                  tagihanInsert.setSKet_7("" + simpatda.getKeterangan());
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
                     massage = "Insert ID " + simpatda.getNpwpd() + " Proses : " + resp_code;
                     if (resp_code.equals("00")) {
                        LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                        logHistory.setId(simpatda.getId());
                        logHistory.setNama(simpatda.getNamaSimpatda());
                        if (!simpatda.getJumlahPajakSimpatda().equals("")) {
                           logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                        } else {
                           logHistory.setJumlahPajak(0.0D);
                        }

                        logHistory.setTahun(simpatda.getTahunSimpatda());
                        logHistory.setBulan(simpatda.getBulanSimpatda());
                        logHistory.setInstansi(simpatda.getInstansi());
                        if (!simpatda.getDenda().equals("")) {
                           logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                        } else {
                           logHistory.setDenda(0.0D);
                        }

                        if (!simpatda.getPokok().equals("")) {
                           logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                        } else {
                           logHistory.setPokok(0.0D);
                        }

                        logHistory.setAlamat(simpatda.getAlamat());
                        long var10 = PstLogHistoryTransaksi.insertExc(logHistory);
                     }
                  }
               }
            }
         } catch (Exception var12) {
            System.out.println("Err Sent CDR :" + var12);
         }
      } catch (Exception var13) {
         System.out.println("Err Err Sent CDR :" + var13);
      }

   }

   public void sentSimpatdaOpenPhr(String where) {
      try {
         try {
            new Vector();
            Vector vSimpatda = SessSimpatda.getListSimpatdaOpenPhr(where);
            EchoTagihanInsert echo = new EchoTagihanInsert();
            if (vSimpatda.size() > 0) {
               for(int i = 0; i < vSimpatda.size(); ++i) {
                  Simpatda simpatda = (Simpatda)vSimpatda.get(i);
                  TagihanInsert tagihanInsert = new TagihanInsert();
                  tagihanInsert.setsUser(AppSetting.USERNAME_PHR);
                  tagihanInsert.setSPassword(AppSetting.PWD_PHR);
                  tagihanInsert.setSNoId("" + simpatda.getId());
                  tagihanInsert.setSNama("" + simpatda.getNamaSimpatda());
                  tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                  tagihanInsert.setSInstansi(AppSetting.INSTANSI_PHR);
                  tagihanInsert.setSKet_1("" + simpatda.getAlamat());
                  tagihanInsert.setSKet_2("" + simpatda.getBulanSimpatda());
                  tagihanInsert.setSKet_3("" + simpatda.getTahunSimpatda());
                  tagihanInsert.setSKet_4("" + simpatda.getPokok());
                  tagihanInsert.setSKet_5("" + simpatda.getDenda());
                  tagihanInsert.setSKet_6("" + simpatda.getKeterangan());
                  tagihanInsert.setSKet_7("" + simpatda.getNpwpd());
                  tagihanInsert.setSKet_8("" + simpatda.getTanggalAwal());
                  tagihanInsert.setSKet_9("" + simpatda.getTanggalAkhir());
                  tagihanInsert.setSKet_10("");
                  tagihanInsert.setSKet_11("");
                  tagihanInsert.setSKet_12("");
                  tagihanInsert.setSKet_13("");
                  String resp_code = "";
                  boolean cekHistory = false;
                  if (!cekHistory) {
                     resp_code = echo.action(tagihanInsert);
                     massage = "Insert ID " + simpatda.getNpwpd() + " Proses : " + resp_code;
                     if (resp_code.equals("00")) {
                        LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                        logHistory.setId(simpatda.getId());
                        logHistory.setNama(simpatda.getNamaSimpatda());
                        if (!simpatda.getJumlahPajakSimpatda().equals("")) {
                           logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                        } else {
                           logHistory.setJumlahPajak(0.0D);
                        }

                        logHistory.setTahun(simpatda.getTahunSimpatda());
                        logHistory.setBulan(simpatda.getBulanSimpatda());
                        logHistory.setInstansi(simpatda.getInstansi());
                        if (!simpatda.getDenda().equals("")) {
                           logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                        } else {
                           logHistory.setDenda(0.0D);
                        }

                        if (!simpatda.getPokok().equals("")) {
                           logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                        } else {
                           logHistory.setPokok(0.0D);
                        }

                        logHistory.setAlamat(simpatda.getAlamat());
                        long var10 = PstLogHistoryTransaksi.insertExc(logHistory);
                     }
                  }
               }
            }
         } catch (Exception var12) {
            System.out.println("Err Sent CDR :" + var12);
         }
      } catch (Exception var13) {
         System.out.println("Err Err Sent CDR :" + var13);
      }

   }

   public synchronized void sentSimpatdaPhrH(String where) {
      setLogErorPosting("");

      try {
         try {
            new Vector();
            Vector vSimpatda = SessSimpatda.getListSimpatdaPhrH(where);
            EchoTagihanInsert echo = new EchoTagihanInsert();
            if (vSimpatda.size() > 0) {
               for(int i = 0; i < vSimpatda.size(); ++i) {
                  Simpatda simpatda = (Simpatda)vSimpatda.get(i);
                  TagihanInsert tagihanInsert = new TagihanInsert();
                  tagihanInsert.setsUser(AppSetting.USERNAME_PHR);
                  tagihanInsert.setSPassword(AppSetting.PWD_PHR);
                  tagihanInsert.setSNoId("" + simpatda.getId());
                  tagihanInsert.setSNama("" + simpatda.getNamaSimpatda());
                  tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                  tagihanInsert.setSInstansi(AppSetting.INSTANSI_PHR);
                  tagihanInsert.setSKet_1("" + simpatda.getNpwpd());
                  tagihanInsert.setSKet_2("" + simpatda.getJenisUsaha());
                  tagihanInsert.setSKet_3("" + simpatda.getAlamat());
                  tagihanInsert.setSKet_4("" + simpatda.getBulanSimpatda());
                  tagihanInsert.setSKet_5("" + simpatda.getTahunSimpatda());
                  tagihanInsert.setSKet_6("" + simpatda.getJatuhTempo());
                  tagihanInsert.setSKet_7("" + simpatda.getPokok());
                  tagihanInsert.setSKet_8("" + simpatda.getTagihanAdmin());
                  tagihanInsert.setSKet_9("" + simpatda.getDenda());
                  tagihanInsert.setSKet_10("" + simpatda.getWaktu());
                  tagihanInsert.setSKet_11("");
                  tagihanInsert.setSKet_12("");
                  tagihanInsert.setSKet_13("");
                  String resp_code = "";
                  boolean cekHistory = false;
                  if (!cekHistory) {
                     resp_code = echo.action(tagihanInsert);
                     massage = "Insert ID " + simpatda.getNpwpd() + " Proses : " + resp_code;
                     if (resp_code.equals("00")) {
                        setLogErorPosting(" Posting Data Pajak :  Berhasil");
                        LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                        logHistory.setId(simpatda.getId());
                        logHistory.setNama(simpatda.getNamaSimpatda());
                        if (!simpatda.getJumlahPajakSimpatda().equals("")) {
                           logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                        } else {
                           logHistory.setJumlahPajak(0.0D);
                        }

                        logHistory.setTahun(simpatda.getTahunSimpatda());
                        logHistory.setBulan(simpatda.getBulanSimpatda());
                        logHistory.setInstansi(simpatda.getInstansi());
                        if (!simpatda.getDenda().equals("")) {
                           logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                        } else {
                           logHistory.setDenda(0.0D);
                        }

                        if (!simpatda.getPokok().equals("")) {
                           logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                        } else {
                           logHistory.setPokok(0.0D);
                        }

                        logHistory.setAlamat(simpatda.getAlamat());
                        long var10 = PstLogHistoryTransaksi.insertExc(logHistory);
                     } else {
                        setLogErorPosting(" Posting Data Pajak :  Gagal");
                     }
                  }
               }
            }
         } catch (Exception var12) {
            System.out.println("Err Sent CDR :" + var12);
            setLogErorPosting(" Posting Data Pajak :  Gagal " + var12);
         }
      } catch (Exception var13) {
         System.out.println("Err Err Sent CDR :" + var13);
         setLogErorPosting(" Posting Data Pajak :  Gagal " + var13);
      }

   }

   public void sentAutoOpenPhr(String where) {
      try {
         try {
            new Vector();
            Vector vSimpatda = SessSimpatda.getListSimpatdaOpenPhrAuto(where);
            EchoTagihanInsert echo = new EchoTagihanInsert();
            if (vSimpatda.size() > 0) {
               for(int i = 0; i < vSimpatda.size(); ++i) {
                  Simpatda simpatda = (Simpatda)vSimpatda.get(i);
                  TagihanInsert tagihanInsert = new TagihanInsert();
                  tagihanInsert.setsUser(AppSetting.USERNAME_PHR);
                  tagihanInsert.setSPassword(AppSetting.PWD_PHR);
                  tagihanInsert.setSNoId("" + simpatda.getId());
                  tagihanInsert.setSNama("" + simpatda.getNamaSimpatda());
                  tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                  tagihanInsert.setSInstansi(AppSetting.INSTANSI_PHR);
                  tagihanInsert.setSKet_1("" + simpatda.getAlamat());
                  tagihanInsert.setSKet_2("" + simpatda.getBulanSimpatda());
                  tagihanInsert.setSKet_3("" + simpatda.getTahunSimpatda());
                  tagihanInsert.setSKet_4("" + simpatda.getPokok());
                  tagihanInsert.setSKet_5("" + simpatda.getDenda());
                  tagihanInsert.setSKet_6("" + simpatda.getKeterangan());
                  tagihanInsert.setSKet_7("" + simpatda.getNpwpd());
                  tagihanInsert.setSKet_8("" + simpatda.getTanggalAwal());
                  tagihanInsert.setSKet_9("" + simpatda.getTanggalAkhir());
                  tagihanInsert.setSKet_10("");
                  tagihanInsert.setSKet_11("");
                  tagihanInsert.setSKet_12("");
                  tagihanInsert.setSKet_13("");
                  String resp_code = "";
                  boolean cekHistory = false;
                  if (!cekHistory) {
                     resp_code = echo.action(tagihanInsert);
                     massage = "Insert ID " + simpatda.getNpwpd() + " Proses : " + resp_code;
                     if (resp_code.equals("00")) {
                        LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                        logHistory.setId(simpatda.getId());
                        logHistory.setNama(simpatda.getNamaSimpatda());
                        if (!simpatda.getJumlahPajakSimpatda().equals("")) {
                           logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                        } else {
                           logHistory.setJumlahPajak(0.0D);
                        }

                        logHistory.setTahun(simpatda.getTahunSimpatda());
                        logHistory.setBulan(simpatda.getBulanSimpatda());
                        logHistory.setInstansi(simpatda.getInstansi());
                        if (!simpatda.getDenda().equals("")) {
                           logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                        } else {
                           logHistory.setDenda(0.0D);
                        }

                        if (!simpatda.getPokok().equals("")) {
                           logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                        } else {
                           logHistory.setPokok(0.0D);
                        }

                        logHistory.setAlamat(simpatda.getAlamat());
                        long var10 = PstLogHistoryTransaksi.insertExc(logHistory);
                     }
                  }
               }
            }
         } catch (Exception var12) {
            System.out.println("Err Sent CDR :" + var12);
         }
      } catch (Exception var13) {
         System.out.println("Err Err Sent CDR :" + var13);
      }

   }

   public synchronized void sentAutoPhrH(String where) {
      if (DTaxIntegrationManager.running) {
         try {
            try {
               new Vector();
               Vector vSimpatda = SessSimpatda.getListSimpatdaPhrHAuto(where);
               EchoTagihanInsert echo = new EchoTagihanInsert();
               if (vSimpatda.size() > 0) {
                  for(int i = 0; i < vSimpatda.size(); ++i) {
                     Simpatda simpatda = (Simpatda)vSimpatda.get(i);
                     TagihanInsert tagihanInsert = new TagihanInsert();
                     TagihanDelete tagihanDelete = new TagihanDelete();
                     if (!simpatda.getId().equals("")) {
                        EchoTagihanDeleteById echoTagihanDeleteById = new EchoTagihanDeleteById();
                        EchoTagihanDeleteById.setLogErorDeteleDataTagihan("");
                        tagihanDelete.setsUser(AppSetting.USERNAME_PHR);
                        tagihanDelete.setsPassword(AppSetting.PWD_PHR);
                        tagihanDelete.setsInstansi(AppSetting.INSTANSI_PHR);
                        tagihanDelete.setsNoId(simpatda.getId());
                        tagihanDelete.setsRecordId("");
                        echoTagihanDeleteById.action(tagihanDelete);

                        try {
                           int var9 = PstLogHistoryTransaksi.deleteloghistoryperid(simpatda.getId());
                        } catch (Exception var13) {
                        }
                     }

                     tagihanInsert.setsUser(AppSetting.USERNAME_PHR);
                     tagihanInsert.setSPassword(AppSetting.PWD_PHR);
                     tagihanInsert.setSNoId("" + simpatda.getId());
                     tagihanInsert.setSNama("" + simpatda.getNamaSimpatda());
                     tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                     tagihanInsert.setSInstansi(AppSetting.INSTANSI_PHR);
                     tagihanInsert.setSKet_1("" + simpatda.getNpwpd());
                     tagihanInsert.setSKet_2("" + simpatda.getJenisUsaha());
                     tagihanInsert.setSKet_3("" + simpatda.getAlamat());
                     tagihanInsert.setSKet_4("" + simpatda.getBulanSimpatda());
                     tagihanInsert.setSKet_5("" + simpatda.getTahunSimpatda());
                     tagihanInsert.setSKet_6("" + simpatda.getJatuhTempo());
                     tagihanInsert.setSKet_7("" + simpatda.getPokok());
                     tagihanInsert.setSKet_8("" + simpatda.getTagihanAdmin());
                     tagihanInsert.setSKet_9("" + simpatda.getDenda());
                     tagihanInsert.setSKet_10("" + simpatda.getWaktu());
                     tagihanInsert.setSKet_11("");
                     tagihanInsert.setSKet_12("");
                     tagihanInsert.setSKet_13("");
                     String resp_code = "";
                     boolean cekHistory = false;
                     if (!cekHistory) {
                        resp_code = echo.action(tagihanInsert);
                        massage = "Insert ID " + simpatda.getNpwpd() + " Proses : " + resp_code;
                        if (resp_code.equals("00")) {
                           LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                           logHistory.setId(simpatda.getId());
                           logHistory.setNama(simpatda.getNamaSimpatda());
                           if (!simpatda.getJumlahPajakSimpatda().equals("")) {
                              logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                           } else {
                              logHistory.setJumlahPajak(0.0D);
                           }

                           logHistory.setTahun(simpatda.getTahunSimpatda());
                           logHistory.setBulan(simpatda.getBulanSimpatda());
                           logHistory.setInstansi(simpatda.getInstansi());
                           if (!simpatda.getDenda().equals("")) {
                              logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                           } else {
                              logHistory.setDenda(0.0D);
                           }

                           if (!simpatda.getPokok().equals("")) {
                              logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                           } else {
                              logHistory.setPokok(0.0D);
                           }

                           logHistory.setAlamat(simpatda.getAlamat());
                           long var11 = PstLogHistoryTransaksi.insertExc(logHistory);
                        }
                     }
                  }
               }
            } catch (Exception var14) {
               System.out.println("Err Sent CDR :" + var14);
            }
         } catch (Exception var15) {
            System.out.println("Err Err Sent CDR :" + var15);
         }
      }

   }

   public void prosesBrr(String var) {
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
                  String whereSent = " WHERE NOP='" + idTagihan + "' AND TAHUN='" + value + "'";
                  if (AppSetting.TYPE_APP_BACKOFFICE == 1) {
                     this.sentPBBIpRotax(whereSent);
                  } else {
                     this.sentPBB(whereSent);
                  }

                  count = 0;
               }
            }
         }
      }

   }

   public void sentPBB(String where) {
      try {
         try {
            new Vector();
            Vector vPBB = SessSimpatda.getListPBB(where);
            EchoTagihanInsert echo = new EchoTagihanInsert();
            if (vPBB.size() > 0) {
               for(int i = 0; i < vPBB.size(); ++i) {
                  Pbb pbb = (Pbb)vPBB.get(i);
                  TagihanInsert tagihanInsert = new TagihanInsert();
                  tagihanInsert.setsUser(AppSetting.USERNAME_PBB);
                  tagihanInsert.setSPassword(AppSetting.PWD_PBB);
                  tagihanInsert.setSNoId("" + pbb.getId());
                  tagihanInsert.setSNama("" + pbb.getNama());
                  tagihanInsert.setJumTagihan(Double.valueOf(pbb.getJumlahTagihan()));
                  tagihanInsert.setSInstansi(AppSetting.INSTANSI_PBB);
                  tagihanInsert.setSKet_1("" + pbb.getNpwpd());
                  tagihanInsert.setSKet_2("" + pbb.getAlamat());
                  tagihanInsert.setSKet_3("" + pbb.getLetakObjectPajak());
                  tagihanInsert.setSKet_4("" + pbb.getTahun());
                  tagihanInsert.setSKet_5("" + pbb.getTglJatuhTempo());
                  tagihanInsert.setSKet_6("" + pbb.getLuasBumi());
                  tagihanInsert.setSKet_7("" + pbb.getLuasBangunan());
                  tagihanInsert.setSKet_8("" + pbb.getnJOPBumi());
                  tagihanInsert.setSKet_9("" + pbb.getnJOPBangunan());
                  tagihanInsert.setSKet_10("" + pbb.getnJOPTKP());
                  tagihanInsert.setSKet_11("" + pbb.getDenda());
                  tagihanInsert.setSKet_12("" + pbb.getFormula());
                  if (!pbb.getJumlahTagihan().equals("")) {
                     double total = Double.valueOf(pbb.getJumlahTagihan());
                     long mylong = (long)total;
                     ConvertAngkaToHuruf convert = new ConvertAngkaToHuruf(mylong);
                     pbb.setTerbilang(convert.getText());
                     tagihanInsert.setSKet_13("" + pbb.getTerbilang());
                  } else {
                     tagihanInsert.setSKet_13("" + pbb.getTerbilang());
                  }

                  String resp_code = "";
                  boolean cekHistory = false;
                  if (!cekHistory) {
                     resp_code = echo.action(tagihanInsert);
                     massage = "Insert ID " + pbb.getNpwpd() + " Proses : " + resp_code;
                     if (resp_code.equals("00")) {
                        LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                        logHistory.setId(pbb.getId());
                        logHistory.setNama(pbb.getNama());
                        if (!pbb.getJumlahTagihan().equals("")) {
                           logHistory.setJumlahPajak(Double.valueOf(pbb.getJumlahTagihan()));
                        } else {
                           logHistory.setJumlahPajak(0.0D);
                        }

                        logHistory.setTahun(pbb.getTahun());
                        logHistory.setBulan("");
                        logHistory.setInstansi(pbb.getInstansi());
                        if (!pbb.getDenda().equals("")) {
                           logHistory.setDenda(Double.valueOf(pbb.getDenda()));
                        } else {
                           logHistory.setDenda(0.0D);
                        }

                        logHistory.setAlamat(pbb.getAlamat());
                        logHistory.setLetakObjeckPajak(pbb.getLetakObjectPajak());
                        if (!pbb.getLuasBangunan().equals("")) {
                           logHistory.setLuasBangunan(Double.valueOf(pbb.getLuasBangunan()));
                        } else {
                           logHistory.setLuasBangunan(0.0D);
                        }

                        if (!pbb.getLuasBumi().equals("")) {
                           logHistory.setLuasBumi(Double.valueOf(pbb.getLuasBumi()));
                        } else {
                           logHistory.setLuasBumi(0.0D);
                        }

                        if (!pbb.getnJOPBangunan().equals("")) {
                           logHistory.setnJOPBangunan(Double.valueOf(pbb.getnJOPBangunan()));
                        } else {
                           logHistory.setnJOPBangunan(0.0D);
                        }

                        if (!pbb.getnJOPBumi().equals("")) {
                           logHistory.setnJOPBumi(Double.valueOf(pbb.getnJOPBumi()));
                        } else {
                           logHistory.setnJOPBumi(0.0D);
                        }

                        if (!pbb.getnJOPTKP().equals("")) {
                           logHistory.setnJOPTKP(Double.valueOf(pbb.getnJOPTKP()));
                        } else {
                           logHistory.setnJOPTKP(0.0D);
                        }

                        long var10 = PstLogHistoryTransaksi.insertExc(logHistory);
                     }
                  }
               }
            }
         } catch (Exception var12) {
            System.out.println("Err Sent CDR :" + var12);
         }
      } catch (Exception var13) {
         System.out.println("Err Err Sent CDR :" + var13);
      }

   }

   public void sentPBBIpRotax(String where) {
      try {
         try {
            new Vector();
            Vector vPBB = SessSimpatda.getListPBBIprotax(where);
            EchoTagihanInsert echo = new EchoTagihanInsert();
            if (vPBB.size() > 0) {
               for(int i = 0; i < vPBB.size(); ++i) {
                  Pbb pbb = (Pbb)vPBB.get(i);
                  double totPambayaran = Double.valueOf(pbb.getJumlahTagihan());
                  double denda = 0;
                  if(pbb.getId().equalsIgnoreCase("510105000105500640") && (pbb.getTahun().equalsIgnoreCase("2009") || pbb.getTahun().equalsIgnoreCase("2010") || pbb.getTahun().equalsIgnoreCase("2011") || pbb.getTahun().equalsIgnoreCase("2012") || pbb.getTahun().equalsIgnoreCase("2013") || pbb.getTahun().equalsIgnoreCase("2014") || pbb.getTahun().equalsIgnoreCase("2015") || pbb.getTahun().equalsIgnoreCase("2016"))){
                    denda = 0;
                  }else {
                    denda = Math.ceil(Double.valueOf(pbb.getDenda()));
                  }
                  double ygHarusDibayar = totPambayaran + denda;

                  try {
                     pbb.setJumlahTagihan(String.valueOf(ygHarusDibayar));
                  } catch (Exception var19) {
                  }

                  TagihanInsert tagihanInsert = new TagihanInsert();
                  tagihanInsert.setsUser(AppSetting.USERNAME_PBB);
                  tagihanInsert.setSPassword(AppSetting.PWD_PBB);
                  tagihanInsert.setSNoId("" + pbb.getId());
                  tagihanInsert.setSNama("" + pbb.getNama());
                  tagihanInsert.setJumTagihan(ygHarusDibayar);
                  tagihanInsert.setSInstansi(AppSetting.INSTANSI_PBB);
                  tagihanInsert.setSKet_1("" + pbb.getNpwpd());
                  tagihanInsert.setSKet_2("" + pbb.getAlamat());
                  tagihanInsert.setSKet_3("" + pbb.getLetakObjectPajak());
                  tagihanInsert.setSKet_4("" + pbb.getTahun());
                  tagihanInsert.setSKet_5("" + pbb.getTglJatuhTempo());
                  tagihanInsert.setSKet_6("" + pbb.getLuasBumi());
                  tagihanInsert.setSKet_7("" + pbb.getLuasBangunan());
                  tagihanInsert.setSKet_8("" + pbb.getnJOPBumi());
                  tagihanInsert.setSKet_9("" + pbb.getnJOPBangunan());
                  tagihanInsert.setSKet_10("" + pbb.getnJOPTKP());

                  try {
                     pbb.setDenda(Formater.formatNumber(denda, "#,###,##0"));
                  } catch (Exception var18) {
                  }

                  tagihanInsert.setSKet_11("" + pbb.getDenda());
                  pbb.setFormula("(" + pbb.getnJOPBumi() + " + " + pbb.getnJOPBangunan() + " - " + pbb.getnJOPTKP() + ") X " + pbb.getTarifSppt() * (pbb.getNjkpSppt() / 100.0D) + " % + " + pbb.getDenda());
                  tagihanInsert.setSKet_12("" + pbb.getFormula());
                  if (!pbb.getJumlahTagihan().equals("")) {
                     double total = Double.valueOf(pbb.getJumlahTagihan());
                     long mylong = (long)total;
                     ConvertAngkaToHuruf convert = new ConvertAngkaToHuruf(mylong);
                     pbb.setTerbilang(convert.getText() + " rupiah ");
                     tagihanInsert.setSKet_13("" + pbb.getTerbilang());
                  } else {
                     tagihanInsert.setSKet_13("" + pbb.getTerbilang());
                  }

                  String resp_code = "";
                  boolean cekHistory = false;
                  if (!cekHistory) {
                     resp_code = echo.action(tagihanInsert);
                     massage = "Insert ID " + pbb.getNpwpd() + " Proses : " + resp_code;
                     if (resp_code.equals("00")) {
                        LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                        logHistory.setId(pbb.getId());
                        logHistory.setNama(pbb.getNama());
                        if (!pbb.getJumlahTagihan().equals("")) {
                           logHistory.setJumlahPajak(Double.valueOf(pbb.getJumlahTagihan()));
                        } else {
                           logHistory.setJumlahPajak(0.0D);
                        }

                        logHistory.setTahun(pbb.getTahun());
                        logHistory.setBulan("");
                        logHistory.setInstansi(pbb.getInstansi());
                        if (!pbb.getDenda().equals("")) {
                           logHistory.setDenda(denda);
                        } else {
                           logHistory.setDenda(0.0D);
                        }

                        logHistory.setAlamat(pbb.getAlamat());
                        logHistory.setLetakObjeckPajak(pbb.getLetakObjectPajak());
                        if (!pbb.getLuasBangunan().equals("")) {
                           logHistory.setLuasBangunan(pbb.getDluasBangunan());
                        } else {
                           logHistory.setLuasBangunan(0.0D);
                        }

                        if (!pbb.getLuasBumi().equals("")) {
                           logHistory.setLuasBumi(pbb.getDluasBumi());
                        } else {
                           logHistory.setLuasBumi(0.0D);
                        }

                        if (!pbb.getnJOPBangunan().equals("")) {
                           logHistory.setnJOPBangunan(pbb.getDnJOPBangunan());
                        } else {
                           logHistory.setnJOPBangunan(0.0D);
                        }

                        if (!pbb.getnJOPBumi().equals("")) {
                           logHistory.setnJOPBumi(pbb.getDnJOPBumi());
                        } else {
                           logHistory.setnJOPBumi(0.0D);
                        }

                        if (!pbb.getnJOPTKP().equals("")) {
                           logHistory.setnJOPTKP(pbb.getDnJOPTKP());
                        } else {
                           logHistory.setnJOPTKP(0.0D);
                        }

                        long var16 = PstLogHistoryTransaksi.insertExc(logHistory);
                     }
                  }
               }
            }
         } catch (Exception var20) {
            System.out.println("Err Sent CDR :" + var20);
         }
      } catch (Exception var21) {
         System.out.println("Err Err Sent CDR :" + var21);
      }

   }

   public void prosesBphtb(String var) {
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
                  String whereSent = " WHERE ID='" + idTagihan + "' AND NOP='" + value + "'";
                  this.sentBphtb(whereSent);
                  count = 0;
               }
            }
         }
      }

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

   public void sentBphtb(String where) {
      try {
         try {
            new Vector();
            Vector vSimpatda = SessSimpatda.getListBphtb(where);
            EchoTagihanInsert echo = new EchoTagihanInsert();
            if (vSimpatda.size() > 0) {
               for(int i = 0; i < vSimpatda.size(); ++i) {
                  Bphtb bphtb = (Bphtb)vSimpatda.get(i);
                  TagihanInsert tagihanInsert = new TagihanInsert();
                  tagihanInsert.setsUser(AppSetting.USERNAME_BPHTB);
                  tagihanInsert.setSPassword(AppSetting.PWD_BPHTB);
                  tagihanInsert.setSNoId("" + bphtb.getId());
                  tagihanInsert.setSNama("" + bphtb.getNama());
                  tagihanInsert.setJumTagihan(Double.valueOf(bphtb.getJumlahTagihan()));
                  tagihanInsert.setSInstansi(AppSetting.INSTANSI_BPHTB);
                  tagihanInsert.setSKet_1("" + bphtb.getNop());
                  tagihanInsert.setSKet_2("" + bphtb.getLetakObjectPajak());
                  String valStr = Formater.formatNumber(Double.valueOf(bphtb.getPokok()), "#,###");
                  tagihanInsert.setSKet_3("" + valStr);
                  String denda = "0";
                  if (!bphtb.getDenda().equals("")) {
                     denda = Formater.formatNumber(Double.valueOf(bphtb.getDenda()), "#,###");
                  }

                  tagihanInsert.setSKet_4("" + denda);
                  tagihanInsert.setSKet_5("");
                  tagihanInsert.setSKet_6("");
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
                     massage = "Insert ID " + bphtb.getId() + " Proses : " + resp_code;
                     if (resp_code.equals("00")) {
                        LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                        logHistory.setId(bphtb.getId());
                        logHistory.setNama(bphtb.getNama());
                        if (!bphtb.getJumlahTagihan().equals("")) {
                           logHistory.setJumlahPajak(Double.valueOf(bphtb.getJumlahTagihan()));
                        } else {
                           logHistory.setJumlahPajak(0.0D);
                        }

                        logHistory.setTahun("");
                        logHistory.setBulan("");
                        logHistory.setInstansi(bphtb.getInstansi());
                        logHistory.setDenda(0.0D);
                        long var12 = PstLogHistoryTransaksi.insertExc(logHistory);
                     }
                  }
               }
            }
         } catch (Exception var14) {
            System.out.println("Err Sent CDR :" + var14);
         }
      } catch (Exception var15) {
         System.out.println("Err Err Sent CDR :" + var15);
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
                  tagihanInsert.setSKet_2("" + bphtb.getPpat());
                  if (!bphtb.getJumTagihan().equals("")) {
                     double total = Double.valueOf(bphtb.getJumTagihan());
                     long mylong = (long)total;
                     ConvertAngkaToHuruf convert = new ConvertAngkaToHuruf(mylong);
                     bphtb.setTerbilang(convert.getText());
                     tagihanInsert.setSKet_3("" + bphtb.getTerbilang());
                  } else {
                     tagihanInsert.setSKet_3("" + bphtb.getTerbilang());
                  }

                  tagihanInsert.setSKet_4("");
                  tagihanInsert.setSKet_5("");
                  tagihanInsert.setSKet_6("");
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
                     massage = "Insert ID " + bphtb.getNoId() + " Proses : " + resp_code;
                     if (resp_code.equals("00")) {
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
                        long var10 = PstLogHistoryTransaksi.insertExc(logHistory);
                     }
                  }
               }
            }
         } catch (Exception var12) {
            System.out.println("Err Sent CDR :" + var12);
         }
      } catch (Exception var13) {
         System.out.println("Err Err Sent CDR :" + var13);
      }

   }

   public void sentAutoBphtb(String where) {
      try {
         try {
            new Vector();
            Vector vSimpatda = SessSimpatda.getListAutoBphtb(where);
            EchoTagihanInsert echo = new EchoTagihanInsert();
            if (vSimpatda.size() > 0) {
               for(int i = 0; i < vSimpatda.size(); ++i) {
                  Bphtb bphtb = (Bphtb)vSimpatda.get(i);
                  TagihanInsert tagihanInsert = new TagihanInsert();
                  tagihanInsert.setsUser(AppSetting.USERNAME_BPHTB);
                  tagihanInsert.setSPassword(AppSetting.PWD_BPHTB);
                  tagihanInsert.setSNoId("" + bphtb.getId());
                  tagihanInsert.setSNama("" + bphtb.getNama());
                  tagihanInsert.setJumTagihan(Double.valueOf(bphtb.getJumlahTagihan()));
                  tagihanInsert.setSInstansi(AppSetting.INSTANSI_BPHTB);
                  tagihanInsert.setSKet_1("" + bphtb.getNop());
                  tagihanInsert.setSKet_2("" + bphtb.getLetakObjectPajak());
                  String valStr = Formater.formatNumber(Double.valueOf(bphtb.getPokok()), "#,###");
                  tagihanInsert.setSKet_3("" + valStr);
                  String denda = "0";
                  if (!bphtb.getDenda().equals("")) {
                     denda = Formater.formatNumber(Double.valueOf(bphtb.getDenda()), "#,###");
                  }

                  tagihanInsert.setSKet_4("" + denda);
                  tagihanInsert.setSKet_5("");
                  tagihanInsert.setSKet_6("");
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
                     massage = "Insert ID " + bphtb.getId() + " Proses : " + resp_code;
                     if (resp_code.equals("00")) {
                        LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                        logHistory.setId(bphtb.getId());
                        logHistory.setTib(Long.parseLong(bphtb.getId()));
                        logHistory.setNama(bphtb.getNama());
                        if (!bphtb.getJumlahTagihan().equals("")) {
                           logHistory.setJumlahPajak(Double.valueOf(bphtb.getJumlahTagihan()));
                        } else {
                           logHistory.setJumlahPajak(0.0D);
                        }

                        logHistory.setTahun("");
                        logHistory.setBulan("");
                        logHistory.setInstansi(bphtb.getInstansi());
                        logHistory.setDenda(0.0D);
                        long var12 = PstLogHistoryTransaksi.insertExc(logHistory);
                     }
                  }
               }
            }
         } catch (Exception var14) {
            System.out.println("Err Sent CDR :" + var14);
         }
      } catch (Exception var15) {
         System.out.println("Err Err Sent CDR :" + var15);
      }

   }

   public void sentAutoPhr(String where) {
      try {
         try {
            new Vector();
            Vector vSimpatda = SessSimpatda.getListSimpatdaAuto(where);
            EchoTagihanInsert echo = new EchoTagihanInsert();
            if (vSimpatda.size() > 0) {
               for(int i = 0; i < vSimpatda.size(); ++i) {
                  Simpatda simpatda = (Simpatda)vSimpatda.get(i);
                  TagihanInsert tagihanInsert = new TagihanInsert();
                  tagihanInsert.setsUser(AppSetting.USERNAME_PHR);
                  tagihanInsert.setSPassword(AppSetting.PWD_PHR);
                  tagihanInsert.setSNoId("" + simpatda.getId());
                  tagihanInsert.setSNama("" + simpatda.getNamaSimpatda());
                  tagihanInsert.setJumTagihan(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                  tagihanInsert.setSInstansi(AppSetting.INSTANSI_PHR);
                  tagihanInsert.setSKet_1("" + simpatda.getAlamat());
                  tagihanInsert.setSKet_2("" + simpatda.getBulanSimpatda());
                  tagihanInsert.setSKet_3("" + simpatda.getTahunSimpatda());
                  tagihanInsert.setSKet_4("" + simpatda.getPokok());
                  tagihanInsert.setSKet_5("" + simpatda.getDenda());
                  tagihanInsert.setSKet_6("" + simpatda.getNoSspdSimpatda());
                  tagihanInsert.setSKet_7("" + simpatda.getKeterangan());
                  tagihanInsert.setSKet_8("");
                  tagihanInsert.setSKet_9("");
                  tagihanInsert.setSKet_10("");
                  tagihanInsert.setSKet_11("");
                  tagihanInsert.setSKet_12("");
                  tagihanInsert.setSKet_13("");
                  String resp_code = "";
                  boolean cekHistory = false;
                  if (!cekHistory) {
                     try {
                        resp_code = echo.action(tagihanInsert);
                        massage = "Insert ID " + simpatda.getNpwpd() + " Proses : " + resp_code;
                        if (resp_code.equals("00")) {
                           LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                           logHistory.setId(simpatda.getId());
                           logHistory.setNama(simpatda.getNamaSimpatda());
                           if (!simpatda.getJumlahPajakSimpatda().equals("")) {
                              logHistory.setJumlahPajak(Double.valueOf(simpatda.getJumlahPajakSimpatda()));
                           } else {
                              logHistory.setJumlahPajak(0.0D);
                           }

                           logHistory.setTahun(simpatda.getTahunSimpatda());
                           logHistory.setBulan(simpatda.getBulanSimpatda());
                           logHistory.setInstansi(simpatda.getInstansi());

                           try {
                              if (!simpatda.getDenda().equals("")) {
                                 logHistory.setDenda(Double.valueOf(simpatda.getDenda()));
                              } else {
                                 logHistory.setDenda(0.0D);
                              }
                           } catch (Exception var13) {
                              logHistory.setDenda(0.0D);
                           }

                           try {
                              if (!simpatda.getPokok().equals("")) {
                                 logHistory.setPokok(Double.valueOf(simpatda.getPokok()));
                              } else {
                                 logHistory.setPokok(0.0D);
                              }
                           } catch (Exception var12) {
                              logHistory.setPokok(0.0D);
                           }

                           logHistory.setAlamat(simpatda.getAlamat());
                           long var10 = PstLogHistoryTransaksi.insertExc(logHistory);
                        }
                     } catch (Exception var14) {
                        DTaxManagerAutomaticPhr.running = false;
                        DTaxManagerAutomaticPhr.note = " Service Stop Cek NPWPD : " + tagihanInsert.getSNoId();
                     }
                  }
               }
            }
         } catch (Exception var15) {
            System.out.println("Err Sent CDR :" + var15);
            DTaxManagerAutomaticPhr.running = false;
            DTaxManagerAutomaticPhr.note = " Service Stop Database view Compare";
         }
      } catch (Exception var16) {
         System.out.println("Err Err Sent CDR :" + var16);
         DTaxManagerAutomaticPhr.running = false;
      }

   }

   public void prosesRetribusi(String var) {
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
                  String whereSent = " WHERE ID='" + idTagihan + "'";
                  this.sentRetribusi(whereSent);
                  count = 0;
               }
            }
         }
      }

   }

   public void sentRetribusi(String where) {
      try {
         try {
            new Vector();
            Vector vRetribusi = SessSimpatda.getListRetribusi(where);
            EchoTagihanInsert echo = new EchoTagihanInsert();
            if (vRetribusi.size() > 0) {
               for(int i = 0; i < vRetribusi.size(); ++i) {
                  Retribusi retribusi = (Retribusi)vRetribusi.get(i);
                  TagihanInsert tagihanInsert = new TagihanInsert();
                  tagihanInsert.setsUser(AppSetting.USERNAME_RETRIBUSI);
                  tagihanInsert.setSPassword(AppSetting.PWD_RETRIBUSI);
                  tagihanInsert.setSNoId("" + retribusi.getNoRekening());
                  tagihanInsert.setSNama("" + retribusi.getNama());
                  tagihanInsert.setJumTagihan(Double.valueOf(retribusi.getJumlahTagihan()));
                  tagihanInsert.setSInstansi(AppSetting.INSTANSI_RETRIBUSI);
                  tagihanInsert.setSKet_1("" + retribusi.getTanggalPenerimaan());
                  tagihanInsert.setSKet_2("");
                  tagihanInsert.setSKet_3("");
                  tagihanInsert.setSKet_4("");
                  tagihanInsert.setSKet_5("");
                  tagihanInsert.setSKet_6("");
                  tagihanInsert.setSKet_7("");
                  tagihanInsert.setSKet_8("");
                  tagihanInsert.setSKet_9("");
                  tagihanInsert.setSKet_10("");
                  tagihanInsert.setSKet_11("");
                  tagihanInsert.setSKet_12("");
                  tagihanInsert.setSKet_13("");
                  String resp_code = "";
                  boolean cekHistory = false;
                  cekHistory = SessSimpatda.checkHistoryRetribusi(retribusi.getNoRekening(), retribusi.getTahun(), retribusi.getBulan(), retribusi.getTanggal());
                  if (!cekHistory) {
                     resp_code = echo.action(tagihanInsert);
                     massage = "Insert ID " + retribusi.getNoRekening() + " Proses : " + resp_code;
                     if (resp_code.equals("00")) {
                        LogHistoryTransaksi logHistory = new LogHistoryTransaksi();
                        logHistory.setId(retribusi.getNoRekening());
                        logHistory.setNama(retribusi.getNama());
                        if (!retribusi.getJumlahTagihan().equals("")) {
                           logHistory.setJumlahPajak(Double.valueOf(retribusi.getJumlahTagihan()));
                        } else {
                           logHistory.setJumlahPajak(0.0D);
                        }

                        logHistory.setTahun(retribusi.getTahun());
                        logHistory.setBulan(retribusi.getBulan());
                        logHistory.setTanggal(retribusi.getTanggal());
                        logHistory.setInstansi(retribusi.getInstansi());
                        logHistory.setIdKey(retribusi.getIdKey());
                        SimpleDateFormat formatter = new SimpleDateFormat("dd-MMM-yy");
                        String dateStringTransaksi = "" + retribusi.getTanggalPenerimaan();

                        try {
                           Date transaksiDate = formatter.parse(dateStringTransaksi);
                           logHistory.setTanggalRetribusi(transaksiDate);
                        } catch (Exception var14) {
                           var14.printStackTrace();
                        }

                        logHistory.setDenda(0.0D);
                        long var17 = PstLogHistoryTransaksi.insertExc(logHistory);
                     }
                  }
               }
            }
         } catch (Exception var15) {
            System.out.println("Err Sent CDR :" + var15);
         }
      } catch (Exception var16) {
         System.out.println("Err Err Sent CDR :" + var16);
      }

   }

   public void inputPaymentPHR(String dateLaporan, String noID) {
      try {
         try {
            new Vector();
            EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
            new Date();
            LaporanPayment laporanPayment = new LaporanPayment();
            laporanPayment.setsUser(AppSetting.USERNAME_PHR);
            laporanPayment.setsPassword(AppSetting.PWD_PHR);
            laporanPayment.setsInstansi(AppSetting.INSTANSI_PHR);
            laporanPayment.setsNoId("" + noID);
            laporanPayment.setsDate("" + dateLaporan);
            Vector vPaymentPhr = echoLaporan.getListPaymentDetailPHR(laporanPayment);
            System.out.println(" data berhasil di ambil dari server ");
            if (vPaymentPhr.size() > 0) {
               for(int i = 0; i < vPaymentPhr.size(); ++i) {
                  System.out.println(" proses pengambilan data ");
                  Payment payment = (Payment)vPaymentPhr.get(i);
                  PaymentPhr paymentPhr = new PaymentPhr();
                  paymentPhr.setNoSspd(payment.getId());
                  paymentPhr.setNpwpd(payment.getNoId());
                  paymentPhr.setMasaPajak("" + payment.getBulan());
                  paymentPhr.setTahunPajak("" + payment.getTahun());
                  double absoluteTagihan = 0.0D;
                  if (!payment.getTagihan().equals("")) {
                     paymentPhr.setJumlahBayar(Double.valueOf(payment.getTagihan()));
                     absoluteTagihan = Math.abs(paymentPhr.getJumlahBayar());
                  } else {
                     paymentPhr.setJumlahBayar(0.0D);
                  }

                  paymentPhr.setNama(payment.getNama());
                  if (!payment.getBiayaAdm().equals("")) {
                     paymentPhr.setBiayaAdministrasi(Double.valueOf(payment.getBiayaAdm()));
                  } else {
                     paymentPhr.setBiayaAdministrasi(0.0D);
                  }

                  if (!payment.getDenda().equals("")) {
                     paymentPhr.setDenda(Double.valueOf(payment.getDenda()));
                  } else {
                     paymentPhr.setDenda(0.0D);
                  }

                  if (!payment.getPokok().equals("")) {
                     paymentPhr.setPokok(Double.valueOf(payment.getPokok()));
                  } else {
                     paymentPhr.setPokok(0.0D);
                  }

                  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                  String dateStringTransaksi = "" + payment.getTglTx();

                  try {
                     Date transaksiDate = formatter.parse(dateStringTransaksi);
                     paymentPhr.setTglRekam(transaksiDate);
                     paymentPhr.setTanggal(transaksiDate);
                  } catch (Exception var23) {
                     var23.printStackTrace();
                  }

                  paymentPhr.setIdPayment(payment.getId());
                  paymentPhr.setStatus(payment.getStsReversal());
                  paymentPhr.setIdRekam("090909090");

                  try {
                     boolean cekHistory = SessSimpatda.checkPaymentPhr(payment.getId());
                     if (cekHistory) {
                        String idKey = SessSimpatda.checkKeyId(payment.getNoId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
                        paymentPhr.setIdKey(idKey);
                        long oid = PstPaymentPhr.insertExc(paymentPhr);
                        long oid2 = PstPaymentPhrAll.insertExc(paymentPhr);
                        if (payment.getStsReversal().equals("1")) {
                           String update = SessSimpatda.updateStatusRaversal(payment.getNoId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
                           String var21 = SessSimpatda.updateStatusRaversalPhrAll(payment.getNoId(), payment.getTahun(), payment.getBulan(), absoluteTagihan);
                        }
                     }
                  } catch (Exception var22) {
                     System.out.print("Tidak bisa proses input payment");
                  }
               }
            }
         } catch (Exception var24) {
            System.out.println("Err Sent CDR :" + var24);
         }
      } catch (Exception var25) {
         System.out.println("Err Err Sent CDR :" + var25);
      }

   }

   public void inputPaymentPHRforOpenPHR(String dateLaporan, String noID) {
      try {
         try {
            new Vector();
            EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
            Date newDay = new Date();
            LaporanPayment laporanPayment = new LaporanPayment();
            laporanPayment.setsUser(AppSetting.USERNAME_PHR);
            laporanPayment.setsPassword(AppSetting.PWD_PHR);
            laporanPayment.setsInstansi(AppSetting.INSTANSI_PHR);
            laporanPayment.setsNoId("" + noID);
            laporanPayment.setsDate("" + dateLaporan);
            Vector vPaymentPhr = echoLaporan.getListPaymentDetailPHRforOpenPhr(laporanPayment);
            if (vPaymentPhr.size() > 0) {
               for(int i = 0; i < vPaymentPhr.size(); ++i) {
                  Payment payment = (Payment)vPaymentPhr.get(i);
                  PaymentPhrforOpenPhr paymentPhr = new PaymentPhrforOpenPhr();
                  paymentPhr.setIdBank(payment.getId());
                  paymentPhr.setInstansi(payment.getInstansi());
                  paymentPhr.setNoId(payment.getNoId());
                  paymentPhr.setNama(payment.getNama());

                  try {
                     if (!payment.getTagihan().equals("")) {
                        paymentPhr.setTagihan(Double.valueOf(payment.getTagihan()));
                     } else {
                        paymentPhr.setTagihan(0.0D);
                     }
                  } catch (Exception var24) {
                  }

                  paymentPhr.setKetTagihan(payment.getKetTagihan());

                  try {
                     if (!payment.getTagihanLain().equals("")) {
                        paymentPhr.setTagihanLain(Double.valueOf(payment.getTagihanLain()));
                     } else {
                        paymentPhr.setTagihanLain(0.0D);
                     }
                  } catch (Exception var23) {
                  }

                  try {
                     if (!payment.getBiayaAdm().equals("")) {
                        paymentPhr.setBiayaAdm(Double.valueOf(payment.getBiayaAdm()));
                     } else {
                        paymentPhr.setBiayaAdm(0.0D);
                     }
                  } catch (Exception var22) {
                  }

                  paymentPhr.setAlamat(payment.getAlamatWp());
                  paymentPhr.setBulan("" + payment.getBulan());
                  paymentPhr.setTahun("" + payment.getTahun());
                  if (!payment.getPokok().equals("")) {
                     paymentPhr.setPokok(Double.valueOf(payment.getPokok()));
                  } else {
                     paymentPhr.setPokok(0.0D);
                  }

                  if (!payment.getDenda().equals("")) {
                     paymentPhr.setDenda(Double.valueOf(payment.getDenda()));
                  } else {
                     paymentPhr.setDenda(0.0D);
                  }

                  paymentPhr.setKeterangan(payment.getKeterangan());
                  paymentPhr.setNpwpd(payment.getNpwp());
                  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                  paymentPhr.setTanggalAkhir(newDay);
                  String dateStringTanggalAwal = "" + payment.getTglAwal();

                  try {
                     Date transaksiDate = formatter.parse(dateStringTanggalAwal);
                     paymentPhr.setTanggalAwal(transaksiDate);
                  } catch (Exception var21) {
                     var21.printStackTrace();
                  }

                  String dateStringTanggalAkhir = "" + payment.getTglAkhir();

                  try {
                     Date transaksiDate = formatter.parse(dateStringTanggalAkhir);
                     paymentPhr.setTanggalAkhir(transaksiDate);
                  } catch (Exception var20) {
                     var20.printStackTrace();
                  }

                  String dateStringTransaksi = "" + payment.getTglTx();

                  try {
                     Date transaksiDate = formatter.parse(dateStringTransaksi);
                     paymentPhr.setTglTransaksi(transaksiDate);
                  } catch (Exception var19) {
                     var19.printStackTrace();
                  }

                  paymentPhr.setStatusBayar(Integer.parseInt(payment.getStsBayar()));
                  paymentPhr.setKdCab(payment.getKdCab());
                  paymentPhr.setKdUser(payment.getKdUser());
                  paymentPhr.setStatusReversal(Integer.parseInt(payment.getStsReversal()));

                  try {
                     boolean cekHistory = SessSimpatda.checkPaymentPhrOpenPhr(payment.getId());
                     if (cekHistory) {
                        long oid = PstPaymentPhrforOpenPhr.insertExc(paymentPhr);
                        if (payment.getStsReversal().equals("1")) {
                           String var17 = SessSimpatda.updateStatusRaversalOpenPhr(payment.getNoId());
                        }
                     }
                  } catch (Exception var18) {
                     System.out.print("Tidak bisa proses input payment");
                  }
               }
            }
         } catch (Exception var25) {
            System.out.println("Err Sent CDR :" + var25);
         }
      } catch (Exception var26) {
         System.out.println("Err Err Sent CDR :" + var26);
      }

   }

   public synchronized void inputPaymentPHRforPhrH(String dateLaporan, String noID) {
      if (DTaxIntegrationManager.running) {
         this.inputPaymentPHRforPhrH(dateLaporan, noID, "");
      }

   }

   public synchronized void inputPaymentPHRforPhrH(String dateLaporan, String noID, String noBuktiBank) {
      try {
         try {
            new Vector();
            EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
            EchoLaporanPaymentDetailSetelahNoBukti echoLaporanSetelahNoBukti = new EchoLaporanPaymentDetailSetelahNoBukti();
            LaporanPayment laporanPayment = new LaporanPayment();
            laporanPayment.setsUser(AppSetting.USERNAME_PHR);
            laporanPayment.setsPassword(AppSetting.PWD_PHR);
            laporanPayment.setsInstansi(AppSetting.INSTANSI_PHR);
            laporanPayment.setsNoId("" + noID);
            laporanPayment.setsDate("" + dateLaporan);
            Vector vPaymentPhr;
            if (noBuktiBank.equals("")) {
               vPaymentPhr = echoLaporan.getListPaymentDetailPHRforPhrH(laporanPayment);
            } else {
               laporanPayment.setsNoBuktiBank(noBuktiBank);
               vPaymentPhr = echoLaporanSetelahNoBukti.getListPaymentDetailPHRforPhrH(laporanPayment);
            }

            if (vPaymentPhr.size() > 0) {
               for(int i = 0; i < vPaymentPhr.size(); ++i) {
                  Payment payment = (Payment)vPaymentPhr.get(i);
                  PaymentPhrforPhrH paymentPhr = new PaymentPhrforPhrH();
                  paymentPhr.setIdBank(payment.getId());
                  paymentPhr.setInstansi(payment.getInstansi());
                  paymentPhr.setNoId(payment.getNoId());
                  paymentPhr.setNama(payment.getNama());

                  try {
                     if (!payment.getTagihan().equals("")) {
                        paymentPhr.setTagihan(Double.valueOf(payment.getTagihan()));
                     } else {
                        paymentPhr.setTagihan(0.0D);
                     }
                  } catch (Exception var25) {
                  }

                  paymentPhr.setKetTagihan(payment.getKetTagihan());

                  try {
                     if (!payment.getTagihanLain().equals("")) {
                        paymentPhr.setTagihanLain(Double.valueOf(payment.getTagihanLain()));
                     } else {
                        paymentPhr.setTagihanLain(0.0D);
                     }
                  } catch (Exception var24) {
                  }

                  try {
                     if (!payment.getBiayaAdm().equals("")) {
                        paymentPhr.setBiayaAdm(Double.valueOf(payment.getBiayaAdm()));
                     } else {
                        paymentPhr.setBiayaAdm(0.0D);
                     }
                  } catch (Exception var23) {
                  }

                  paymentPhr.setAlamat(payment.getAlamatWp());
                  paymentPhr.setBulan("" + payment.getBulan());
                  paymentPhr.setTahun("" + payment.getTahun());
                  if (!payment.getPokok().equals("")) {
                     paymentPhr.setPokok(Double.valueOf(payment.getPokok()));
                  } else {
                     paymentPhr.setPokok(0.0D);
                  }

                  if (!payment.getDenda().equals("")) {
                     paymentPhr.setDenda(Double.valueOf(payment.getDenda()));
                  } else {
                     paymentPhr.setDenda(0.0D);
                  }

                  if (!payment.getTagihanAdmin().equals("")) {
                     paymentPhr.setTagihanAdmin(Double.valueOf(payment.getTagihanAdmin()));
                  } else {
                     paymentPhr.setTagihanAdmin(0.0D);
                  }

                  paymentPhr.setNpwpd(payment.getNpwp());
                  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                  String dateStringJatuhTempo = "" + payment.getTglJatuhTempo();

                  try {
                     Date transaksiDate = formatter.parse(dateStringJatuhTempo);
                     paymentPhr.setTglJatuhTemp(transaksiDate);
                  } catch (Exception var22) {
                     var22.printStackTrace();
                  }

                  String dateStringWaktu = "" + payment.getWaktu();

                  try {
                     Date transaksiDate = formatter.parse(dateStringWaktu);
                     paymentPhr.setWaktu(transaksiDate);
                  } catch (Exception var21) {
                     var21.printStackTrace();
                  }

                  String dateStringTransaksi = "" + payment.getTglTx();

                  try {
                     Date transaksiDate = formatter.parse(dateStringTransaksi);
                     paymentPhr.setTglTransaksi(transaksiDate);
                  } catch (Exception var20) {
                     var20.printStackTrace();
                  }

                  paymentPhr.setStatusBayar(Integer.parseInt(payment.getStsBayar()));
                  paymentPhr.setKdCab(payment.getKdCab());
                  paymentPhr.setKdUser(payment.getKdUser());
                  paymentPhr.setStatusReversal(Integer.parseInt(payment.getStsReversal()));

                  try {
                     boolean cekHistory = SessSimpatda.checkPaymentPhrForPhrH(payment.getId());
                     if (cekHistory) {
                        long oid = PstPaymentPhrforPhrH.insertExc(paymentPhr);
                        if (payment.getStsReversal().equals("1")) {
                           String var18 = SessSimpatda.updateStatusRaversalPhrH(payment.getNoId());
                        }
                     }
                  } catch (Exception var19) {
                     System.out.print("Tidak bisa proses input payment");
                  }
               }
            }
         } catch (Exception var26) {
            System.out.println("Err Sent CDR :" + var26);
         }
      } catch (Exception var27) {
         System.out.println("Err Err Sent CDR :" + var27);
      }

   }

   public void inputPaymentPBB(String dateLaporan, String noID) {
      try {
         try {
            new Vector();
            EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
            new Date();
            LaporanPayment laporanPayment = new LaporanPayment();
            laporanPayment.setsUser(AppSetting.USERNAME_PBB);
            laporanPayment.setsPassword(AppSetting.PWD_PBB);
            laporanPayment.setsInstansi(AppSetting.INSTANSI_PBB);
            laporanPayment.setsNoId("" + noID);
            laporanPayment.setsDate("" + dateLaporan);
            Vector vPaymentPBB = echoLaporan.getListPaymentDetailPBB(laporanPayment);
            if (vPaymentPBB.size() > 0) {
               for(int i = 0; i < vPaymentPBB.size(); ++i) {
                  Payment payment = (Payment)vPaymentPBB.get(i);
                  PaymentPbb paymentPbb = new PaymentPbb();
                  paymentPbb.setIdPaymentBank(Long.parseLong(payment.getId()));
                  paymentPbb.setKdPropinsi("");
                  paymentPbb.setKdDati2("");
                  paymentPbb.setKdKecamata("");
                  paymentPbb.setKdKelurahan("");
                  paymentPbb.setKdBlok("");
                  paymentPbb.setNoUrut("");
                  paymentPbb.setKdJnsOp("");
                  paymentPbb.setThnPajakSppt("" + payment.getTahun());
                  paymentPbb.setPembayaranSpptKe(0.0D);
                  paymentPbb.setKdKanwilBank("");
                  paymentPbb.setKdKppbbBank("");
                  paymentPbb.setKdBankTunggal("");
                  paymentPbb.setKdBankPersepsi("");
                  paymentPbb.setKdTp("");
                  if (!payment.getDenda().equals("")) {
                     paymentPbb.setDendaSppt(Double.valueOf(payment.getDenda()));
                  }

                  if (!payment.getTagihan().equals("")) {
                     paymentPbb.setJmlSpptYgDibayar(Double.valueOf(payment.getTagihan()));
                  }

                  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                  String dateStringTransaksi = "" + payment.getTglTx();

                  try {
                     Date transaksiDate = formatter.parse(dateStringTransaksi);
                     paymentPbb.setTglPembayaranSppt(transaksiDate);
                     paymentPbb.setTglRekamByrSppt(transaksiDate);
                  } catch (Exception var19) {
                     var19.printStackTrace();
                  }

                  paymentPbb.setNop(Long.valueOf(payment.getNoId()));
                  paymentPbb.setNipRekamByrSppt("090909090");
                  paymentPbb.setStatus(Integer.parseInt(payment.getStsReversal()));

                  try {
                     boolean cekHistory = SessSimpatda.checkPaymentPBB(payment.getId());
                     if (cekHistory) {
                        String idKey = SessSimpatda.checkKeyIdPbb(payment.getNoId(), payment.getTahun(), payment.getBulan(), 0.0D);
                        paymentPbb.setIdKey(idKey);

                        long oid;
                        try {
                           oid = PstPaymentPbbHistory.insertExc(paymentPbb);
                        } catch (Exception var17) {
                           System.err.println("tidak masuk history payment pbb");
                        }

                        oid = PstPaymentPbb.insertExc(paymentPbb);
                        if (payment.getStsReversal().equals("1")) {
                           String var16 = SessSimpatda.updateStatusRaversalPbb(payment.getNoId(), payment.getTahun(), payment.getBulan(), 0.0D);
                        }
                     }
                  } catch (Exception var18) {
                     System.out.print("Tidak bisa proses input payment");
                  }
               }
            }
         } catch (Exception var20) {
            System.out.println("Err inputPaymentPBB :" + var20);
         }
      } catch (Exception var21) {
         System.out.println("Err inputPaymentPBB :" + var21);
      }

   }

   public void inputPaymentPBBIproTax(String dateLaporan, String noID) {
      try {
         try {
            new Vector();
            EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
            new Date();
            LaporanPayment laporanPayment = new LaporanPayment();
            laporanPayment.setsUser(AppSetting.USERNAME_PBB);
            laporanPayment.setsPassword(AppSetting.PWD_PBB);
            laporanPayment.setsInstansi(AppSetting.INSTANSI_PBB);
            laporanPayment.setsNoId("" + noID);
            laporanPayment.setsDate("" + dateLaporan);
            Vector vPaymentPBB = echoLaporan.getListPaymentDetailPBB(laporanPayment);
            if (vPaymentPBB.size() > 0) {
               for(int i = 0; i < vPaymentPBB.size(); ++i) {                  
                  Payment payment = (Payment)vPaymentPBB.get(i);
                  PaymentPbbIprotax paymentPbb = new PaymentPbbIprotax();
                  String nop = payment.getNoId();
                  if(payment.getId().equalsIgnoreCase( "4175638238")){
                      continue;
                  }
                  PbbIprotax pbbIprotax = PstPbbIprotax.checkNOp(nop, payment.getTahun());
                  paymentPbb.setKdProvinsi(pbbIprotax.getKdProvinsi());
                  paymentPbb.setKdDati2(pbbIprotax.getKdDati2());
                  paymentPbb.setKdKecamatan(pbbIprotax.getKdKecamatan());
                  paymentPbb.setKdKelurahan(pbbIprotax.getKdKelurahan());
                  paymentPbb.setKdBlock(pbbIprotax.getKdBlock());
                  paymentPbb.setNoUrut(pbbIprotax.getNoUrut());
                  paymentPbb.setNoJnsOp(pbbIprotax.getNoJnsOp());
                  paymentPbb.setThnPajakSppt("" + payment.getTahun());
                  int noUrut = PstPaymentPbbIprotax.getCount(" NOP ='" + nop + "' AND THN_PAJAK_SPPT='" + payment.getTahun() + "'");
                  if (noUrut == 0) {
                     ++noUrut;
                  } else {
                     ++noUrut;
                  }

                  paymentPbb.setPembayaranSpptKe(noUrut);
                  if (!payment.getDenda().equals("")) {
                     paymentPbb.setJmlDendaSppt(Double.parseDouble(FRMHandler.deFormatStringDecimal(payment.getDenda())));
                  }

                  if (!payment.getTagihan().equals("")) {
                     paymentPbb.setJmlPbbYgDibayar(Double.valueOf(payment.getTagihan()));
                  }

                  paymentPbb.setUraianBayarSppt("");
                  paymentPbb.setKdSumberData("0");
                  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                  String dateStringTransaksi = "" + payment.getTglTx();

                  try {
                     Date transaksiDate = formatter.parse(dateStringTransaksi);
                     paymentPbb.setTglPembayaranSppt(transaksiDate);
                     paymentPbb.setTglRekamByrSppt(transaksiDate);
                  } catch (Exception var21) {
                     var21.printStackTrace();
                  }

                  paymentPbb.setNoTransaksiByrSppt("" + payment.getKetTagihan());
                  paymentPbb.setNoTransaksiByrSpptKolektif("");
                  paymentPbb.setNoTransaksiByrSpptBank("" + payment.getId());
                  paymentPbb.setKdBankTunggal("00");
                  paymentPbb.setKdBankPersepsi("00");
                  paymentPbb.setKdTp("05");
                  paymentPbb.setUserBankRekam(payment.getKdUser());
                  paymentPbb.setStatus(Integer.parseInt(payment.getStsReversal()));
                  paymentPbb.setStatusRaversal(Integer.parseInt(payment.getStsReversal()));
                  paymentPbb.setNamaPenyetor(payment.getNama());

                  try {
                     boolean cekHistory = PstPaymentPbbIprotax.checkPaymentPBBIprotax(payment.getId());
                     long var10000;
                     if (payment.getStsReversal().equals("1")) {
                        if (paymentPbb.getJmlPbbYgDibayar() > 0.0D) {
                           boolean cekRaversalData = SessPbbIprotax.checkPaymentPBBRaversalIprotax(payment.getId());
                           if (cekRaversalData) {
                              int oid = SessPbbIprotax.DeleteDataPembayaran(payment.getId(), paymentPbb.getKdProvinsi(), paymentPbb.getKdDati2(), paymentPbb.getKdKecamatan(), paymentPbb.getKdKelurahan(), paymentPbb.getKdBlock(), paymentPbb.getNoUrut(), paymentPbb.getNoJnsOp(), paymentPbb.getThnPajakSppt(), "0");
                              if (oid != 0) {
                                 var10000 = (long)SessPbbIprotax.UpdateDataTagihan(paymentPbb.getKdProvinsi(), paymentPbb.getKdDati2(), paymentPbb.getKdKecamatan(), paymentPbb.getKdKelurahan(), paymentPbb.getKdBlock(), paymentPbb.getNoUrut(), paymentPbb.getNoJnsOp(), paymentPbb.getThnPajakSppt(), "0");
                              }
                           } else {
                              boolean var26 = SessPbbIprotax.insertPaymentPbbRaversalIprotax(paymentPbb);
                           }
                        }
                     } else if (cekHistory) {
                        long oid = PstPaymentPbbIprotax.insertExc(paymentPbb);
                        if (oid != 0L) {
                           var10000 = (long)SessPbbIprotax.UpdateDataTagihan(paymentPbb.getKdProvinsi(), paymentPbb.getKdDati2(), paymentPbb.getKdKecamatan(), paymentPbb.getKdKelurahan(), paymentPbb.getKdBlock(), paymentPbb.getNoUrut(), paymentPbb.getNoJnsOp(), paymentPbb.getThnPajakSppt(), "1");
                        }
                     }
                  } catch (Exception var20) {
                     System.out.print("Tidak bisa proses input payment");
                  }
               }
            }
         } catch (Exception var22) {
            System.out.println("Err inputPaymentPBB :" + var22);
         }
      } catch (Exception var23) {
         System.out.println("Err inputPaymentPBB :" + var23);
      }

   }

   public void inputPaymentBphtb(String dateLaporan, String noID) {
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
            Vector vPaymentBphtb = echoLaporan.getListPaymentDetailBPHTB(laporanPayment);
            if (vPaymentBphtb.size() > 0) {
               for(int i = 0; i < vPaymentBphtb.size(); ++i) {
                  Payment payment = (Payment)vPaymentBphtb.get(i);
                  PaymentBphtb paymentBphtb = new PaymentBphtb();
                  paymentBphtb.setNoTib(Long.valueOf(payment.getNoId()));
                  paymentBphtb.setIdPaymentBank(Long.valueOf(payment.getId()));
                  if (!payment.getTagihan().equals("")) {
                     paymentBphtb.setJumlahBayar(Double.valueOf(payment.getTagihan()));
                  }

                  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                  String dateStringTransaksi = "" + payment.getTglTx();

                  try {
                     Date transaksiDate = formatter.parse(dateStringTransaksi);
                     paymentBphtb.setTglBayar(transaksiDate);
                  } catch (Exception var18) {
                     var18.printStackTrace();
                  }

                  paymentBphtb.setStatus(Integer.parseInt(payment.getStsReversal()));

                  try {
                     boolean cekHistory = SessSimpatda.checkPaymentBphtb(payment.getId());
                     if (cekHistory) {
                        String idKey = SessSimpatda.checkKeyIdBphtb(payment.getNoId(), payment.getTahun(), payment.getBulan(), 0.0D);
                        paymentBphtb.setIdKey(idKey);
                        long oid = PstPaymentBphtb.insertExc(paymentBphtb);
                        if (payment.getStsReversal().equals("1")) {
                           String var16 = SessSimpatda.updateStatusRaversalBphtb(payment.getNoId(), payment.getTahun(), payment.getBulan(), 0.0D);
                        }
                     }
                  } catch (Exception var17) {
                     System.out.print("Tidak bisa proses input payment");
                  }
               }
            }
         } catch (Exception var19) {
            System.out.println("inputPaymentBphtb :" + var19);
         }
      } catch (Exception var20) {
         System.out.println("inputPaymentBphtb :" + var20);
      }

   }

   public void inputPaymentBphtbIprotax(String dateLaporan, String noID) {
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
                  Payment payment = (Payment)vPaymentBphtb.get(i);
                  PaymentBphtbIprotax paymentBphtb = new PaymentBphtbIprotax();
                  String nop = payment.getNoId();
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
                  paymentBphtb.setTglPembayaranReal(bphtbIprotax.getTglBayar());
                  if (!payment.getTagihan().equals("")) {
                     paymentBphtb.setBphtbSdhBayar(Math.abs(Double.valueOf(payment.getTagihan())));
                  }

                  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                  String dateStringTransaksi = "" + payment.getTglTx();

                  try {
                     Date transaksiDate = formatter.parse(dateStringTransaksi);
                     paymentBphtb.setTglPembayaran(transaksiDate);
                  } catch (Exception var24) {
                     var24.printStackTrace();
                  }

                  paymentBphtb.setNoTransBayar("" + (payment.getKetTagihan().equals("") ? "0" : payment.getKetTagihan()));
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
                  paymentBphtb.setNmPenyetor("Interkoneksi");
                  paymentBphtb.setKdSumberData("0");
                  paymentBphtb.setNoTransaksiBayar("0");
                  paymentBphtb.setNoTransaksiBayarBank(payment.getId());
                  paymentBphtb.setStatus(Integer.parseInt(payment.getStsReversal()));

                  try {
                     boolean cekHistory = SessSimpatda.checkPaymentBphtb(payment.getId());
                     if (cekHistory) {
                        String idKey = SessSimpatda.checkKeyIdBphtb(payment.getNoId(), payment.getTahun(), payment.getBulan(), 0.0D);
                        String whereUpdate;
                        String sql;
                        int var20;
                        if (payment.getStsReversal().equals("1")) {
                           boolean cekHistoryReversal = SessSimpatda.checkPaymentBphtbReversal(payment.getId());
                           if (cekHistoryReversal) {
                              boolean zzz = SessSimpatda.insertPaymentPbbRaversalIprotax(paymentBphtb);
                              whereUpdate = "KD_PROPINSI = '" + bphtbIprotax.getKdPropinsi() + "' AND " + "KD_DATI2 = '" + bphtbIprotax.getKdDati2() + "' AND THN_BPHTB = '" + bphtbIprotax.getThnBphtb() + "' " + " AND BLN_BPHTB = '" + bphtbIprotax.getBlnBphtb() + "'  AND TGL_BPHTB = '" + bphtbIprotax.getTglBphtb() + "' " + " AND NO_URUT_BPHTB = '" + bphtbIprotax.getNoUrutBphtb() + "' AND INDEKS_BPHTB = '" + bphtbIprotax.getIndeksBphtb() + "'";
                              sql = " UPDATE IPROTAXBPHTB.DAT_SSB_WP SET KD_BANK_TUNGGAL = '00', KD_BANK_PERSEPSI = '00', NO_TRANS_BAYAR = '0', TGL_BAYAR_SSB_WP = NULL WHERE " + whereUpdate;

                              try {
                                 var20 = DBHandler.execUpdate(sql);
                              } catch (DBException var22) {
                                 var22.printStackTrace();
                              }
                           }
                        } else {
                           long oid = PstPaymentBphtbIprotax.insertExc(paymentBphtb);
                           whereUpdate = "KD_PROPINSI = '" + bphtbIprotax.getKdPropinsi() + "' AND " + "KD_DATI2 = '" + bphtbIprotax.getKdDati2() + "' AND THN_BPHTB = '" + bphtbIprotax.getThnBphtb() + "' " + " AND BLN_BPHTB = '" + bphtbIprotax.getBlnBphtb() + "'  AND TGL_BPHTB = '" + bphtbIprotax.getTglBphtb() + "' " + " AND NO_URUT_BPHTB = '" + bphtbIprotax.getNoUrutBphtb() + "' AND INDEKS_BPHTB = '" + bphtbIprotax.getIndeksBphtb() + "'";
                           sql = " UPDATE IPROTAXBPHTB.DAT_SSB_WP SET KD_BANK_TUNGGAL = '00', KD_BANK_PERSEPSI = '00', NO_TRANS_BAYAR = '" + payment.getId() + "'" + ", TGL_BAYAR_SSB_WP = TO_DATE('" + Formater.formatDate(paymentBphtb.getTglPembayaran(), "yyyy-MM-dd") + "','YYYY-MM-DD') WHERE " + whereUpdate;

                           try {
                              var20 = DBHandler.execUpdate(sql);
                           } catch (DBException var21) {
                              var21.printStackTrace();
                           }
                        }
                     }
                  } catch (Exception var23) {
                     System.out.print("Tidak bisa proses input payment");
                  }
               }
            }
         } catch (Exception var25) {
            System.out.println("inputPaymentBphtb :" + var25);
         }
      } catch (Exception var26) {
         System.out.println("inputPaymentBphtb :" + var26);
      }

   }

   public void inputPaymentRetribusi(String dateLaporan, String noID) {
      try {
         try {
            new Vector();
            EchoLaporanPaymentDetail echoLaporan = new EchoLaporanPaymentDetail();
            new Date();
            LaporanPayment laporanPayment = new LaporanPayment();
            laporanPayment.setsUser(AppSetting.USERNAME_RETRIBUSI);
            laporanPayment.setsPassword(AppSetting.PWD_RETRIBUSI);
            laporanPayment.setsInstansi(AppSetting.INSTANSI_RETRIBUSI);
            laporanPayment.setsNoId("" + noID);
            laporanPayment.setsDate("" + dateLaporan);
            Vector vPaymentRetribusi = echoLaporan.getListPaymentDetailRetribusi(laporanPayment);
            if (vPaymentRetribusi.size() > 0) {
               for(int i = 0; i < vPaymentRetribusi.size(); ++i) {
                  Payment payment = (Payment)vPaymentRetribusi.get(i);
                  PaymentRetribusi paymentRetribusi = new PaymentRetribusi();
                  paymentRetribusi.setIdPaymentBank(Long.parseLong(payment.getId()));
                  paymentRetribusi.setNoRekening(payment.getNoId());
                  paymentRetribusi.setNama(payment.getNama());
                  SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
                  DateFormat formatter2 = new SimpleDateFormat("dd-MM-yy");
                  String dateInString = "" + payment.getTanggalTagihan();
                  String dateStringTransaksi = "" + payment.getTglTx();
                  String dateSearch = "";
                  String strYear = "";
                  String strMonth = "";
                  String strDate = "";

                  try {
                     Date transaksiDate = formatter.parse(dateStringTransaksi);
                     Date date = formatter2.parse(dateConvert(dateInString));
                     paymentRetribusi.setTanggalTagihan(date);
                     paymentRetribusi.setTanggalPembayaran(transaksiDate);
                     dateSearch = Formater.formatDate(date, "yyyy-MM-dd");
                     strYear = String.valueOf(date.getYear() + 1900);
                     strMonth = String.valueOf(date.getMonth() + 1);
                     strDate = String.valueOf(date.getDate());
                     if (strMonth.length() == 1) {
                        strMonth = "0" + strMonth;
                     }

                     if (strDate.length() == 1) {
                        strDate = "0" + strDate;
                     }

                     paymentRetribusi.setMasaPajak(strMonth);
                     paymentRetribusi.setTahun(strYear);
                  } catch (Exception var24) {
                     var24.printStackTrace();
                  }

                  if (!payment.getTagihanLain().equals("")) {
                     paymentRetribusi.setJumlahTagihan(Double.valueOf(payment.getTagihanLain()));
                  }

                  paymentRetribusi.setIdRekam("090909090");
                  paymentRetribusi.setStatusReversal(Integer.valueOf(payment.getStsReversal()));

                  try {
                     boolean cekHistory = SessSimpatda.checkPaymentRetribusi(payment.getId());
                     if (cekHistory) {
                        String idKey = SessSimpatda.checkKeyIdRetribusi(payment.getNoId(), strYear, strMonth, strDate);
                        paymentRetribusi.setIdKey(idKey);
                        long oid = PstPaymentRetribusi.insertExc(paymentRetribusi);
                        if (payment.getStsReversal().equals("1")) {
                           SessSimpatda.updateStatusRaversalRetribusi(payment.getNoId(), dateSearch, payment.getBulan(), paymentRetribusi.getJumlahTagihan());
                        }
                     }
                  } catch (Exception var23) {
                     System.out.print("Tidak bisa proses input payment");
                  }
               }
            }
         } catch (Exception var25) {
            System.out.println("inputPaymentBphtb :" + var25);
         }
      } catch (Exception var26) {
         System.out.println("inputPaymentBphtb :" + var26);
      }

   }

   public static int getIdleSleepTime(long current, long delay, long quarter, long day, long night) {
      long gap = 0L;
      if (current < delay) {
         System.out.println("_______________ start service monitoy sebelum delay");
         gap = delay - current - 100L;
         return (int)gap;
      } else if (current == delay) {
         System.out.println("_______________ start service monitoy sama delay");
         return 0;
      } else if (current > delay && current < quarter) {
         System.out.println("_______________ start service monitoy sebelum quarter");
         gap = quarter - current - 100L;
         return (int)gap;
      } else if (current == quarter) {
         System.out.println("_______________  start service monitoy sama delay");
         return 0;
      } else if (current > quarter && current < day) {
         System.out.println("_______________  start service monitoy sebelum day");
         gap = day - current - 100L;
         return (int)gap;
      } else if (current == day) {
         System.out.println("_______________  start service monitoy sama day");
         return 0;
      } else if (current > day && current < night) {
         System.out.println("_______________  start service monitoy sebelum night");
         gap = night - current - 100L;
         return (int)gap;
      } else if (current == night) {
         System.out.println("_______________  start service monitoy sama delay");
         return 0;
      } else {
         System.out.println("_______________  start service monitoy sebelum delay besoknya");
         gap = delay - current - 100L;
         return (int)gap;
      }
   }

   public void sentDataBI(String where) {
      try {
         new SearchDataPajak();
         Date dStartDate = new Date();
         String startDate = "";
         String endDate = "";

         try {
            startDate = Formater.formatDate(dStartDate, "yyyy-MM-dd");
         } catch (Exception var14) {
            var14.printStackTrace();
         }

         try {
            endDate = Formater.formatDate(dStartDate, "yyyy-MM-dd");
         } catch (Exception var13) {
            var13.printStackTrace();
         }

         new Vector();
         Vector vPajakDetail = PstPajakTypeDetail.list(0, 0, "", "");
         if (vPajakDetail.size() > 0) {
            for(int i = 0; i < vPajakDetail.size(); ++i) {
               PajakTypeDetail pajakTypeDetail = (PajakTypeDetail)vPajakDetail.get(i);
               SearchDataPajak searchDataPajak = new SearchDataPajak();
               searchDataPajak.setPajakDetailId(pajakTypeDetail.getOID());
               searchDataPajak.setStartDate(startDate);
               searchDataPajak.setEndDate(endDate);
               searchDataPajak.setQueryPajak(pajakTypeDetail.getPajakQuery());
               searchDataPajak.setColomDate(pajakTypeDetail.getColomDate());
               int hasilDelete = SessDataPajak.deleteDataPajak(searchDataPajak);
               Vector vDataPajak = SessDataPajak.getListDataPajak(searchDataPajak);

               try {
                  SessDataPajak.action(4, searchDataPajak, vDataPajak, pajakTypeDetail);
               } catch (Exception var12) {
               }
            }
         }
      } catch (Exception var15) {
      }

   }

   public static String dateConvert(String dateString) {
      String[] arr = dateString.split("-");
      String day = arr[0];
      String month = arr[1];
      String year = arr[2];
      String date = "";
      String realMonth = "";
      byte var8 = -1;
      switch(month.hashCode()) {
      case 64750:
         if (month.equals("AGT")) {
            var8 = 7;
         }
         break;
      case 65027:
         if (month.equals("APR")) {
            var8 = 3;
         }
         break;
      case 67570:
         if (month.equals("DES")) {
            var8 = 11;
         }
         break;
      case 69475:
         if (month.equals("FEB")) {
            var8 = 1;
         }
         break;
      case 73207:
         if (month.equals("JAN")) {
            var8 = 0;
         }
         break;
      case 73825:
         if (month.equals("JUL")) {
            var8 = 6;
         }
         break;
      case 73827:
         if (month.equals("JUN")) {
            var8 = 5;
         }
         break;
      case 76094:
         if (month.equals("MAR")) {
            var8 = 2;
         }
         break;
      case 76209:
         if (month.equals("MEI")) {
            var8 = 4;
         }
         break;
      case 77493:
         if (month.equals("NOV")) {
            var8 = 10;
         }
         break;
      case 78328:
         if (month.equals("OKT")) {
            var8 = 9;
         }
         break;
      case 81982:
         if (month.equals("SEP")) {
            var8 = 8;
         }
      }

      switch(var8) {
      case 0:
         realMonth = "01";
         break;
      case 1:
         realMonth = "02";
         break;
      case 2:
         realMonth = "03";
         break;
      case 3:
         realMonth = "04";
         break;
      case 4:
         realMonth = "05";
         break;
      case 5:
         realMonth = "06";
         break;
      case 6:
         realMonth = "07";
         break;
      case 7:
         realMonth = "08";
         break;
      case 8:
         realMonth = "09";
         break;
      case 9:
         realMonth = "10";
         break;
      case 10:
         realMonth = "11";
         break;
      case 11:
         realMonth = "12";
      }

      date = day + "-" + realMonth + "-" + year;
      return date;
   }

   public static int getIdleSleepTime(long current, long delay) {
      long gap = 0L;
      if (current < delay) {
         System.out.println("_______________ start service monitoy sebelum delay");
         gap = delay - current - 100L;
         return (int)gap;
      } else {
         return (int)gap;
      }
   }

   public long getSleepTimeMinute() {
      return this.sleepTimeMinute;
   }

   public void setSleepTimeMinute(long sleepTimeMinute) {
      this.sleepTimeMinute = sleepTimeMinute;
   }
}