    package com.dimata.dtaxintegration.session;

import com.dimata.dtaxintegration.entity.inquery.Bphtb;
import com.dimata.dtaxintegration.entity.inquery.BphtbIprotax;
import com.dimata.dtaxintegration.entity.inquery.Pbb;
import com.dimata.dtaxintegration.entity.inquery.Retribusi;
import com.dimata.dtaxintegration.entity.inquery.Simpatda;
import com.dimata.dtaxintegration.entity.loghistory.PstLogHistoryTransaksi;
import com.dimata.dtaxintegration.entity.payment.PaymentBphtbIprotax;
import com.dimata.dtaxintegration.entity.payment.PaymentBphtbRaversalIprotax;
import com.dimata.dtaxintegration.entity.payment.PstPaymentBphtb;
import com.dimata.dtaxintegration.entity.payment.PstPaymentBphtbIprotax;
import com.dimata.dtaxintegration.entity.payment.PstPaymentBphtbRaversalIprotax;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPbb;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentRetribusi;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.db.DBHandler;
import com.dimata.qdep.db.DBResultSet;
import com.dimata.util.Formater;
import com.dimata.webclient.AppSetting;
import java.sql.ResultSet;
import java.util.Calendar;
import java.util.Date;
import java.util.Vector;

public class SessSimpatda {
   public static Vector getListSimpatda(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";
      String var4 = "";

      try {
         sql = "SELECT ID, replace(NAMA, '''', '') AS NAMA, JUMLAH, INSTANSI, MASA_PAJAK, TAHUN_PAJAK, ALAMAT, POKOK, DENDA, ID_KEY, NO_SPTPD FROM VIEW_SIMPATDA ";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);
         ResultSet rs = dbrs.getResultSet();

         while(rs.next()) {
            Simpatda simpatda = new Simpatda();
            simpatda.setId(rs.getString("ID"));
            simpatda.setNpwpd(rs.getString("ID"));
            simpatda.setNamaSimpatda(rs.getString("NAMA"));
            simpatda.setJumlahPajakSimpatda(rs.getString("JUMLAH"));
            simpatda.setInstansi(rs.getString("INSTANSI"));
            simpatda.setAlamat(rs.getString("ALAMAT"));
            simpatda.setBulanSimpatda(rs.getString("MASA_PAJAK"));
            simpatda.setTahunSimpatda(rs.getString("TAHUN_PAJAK"));
            simpatda.setPokok(rs.getString("POKOK"));
            simpatda.setDenda(rs.getString("DENDA"));
            simpatda.setNoSspdSimpatda(rs.getString("NO_SPTPD"));
            simpatda.setKeterangan(rs.getString("ID_KEY"));
            result.add(simpatda);
         }

         rs.close();
         Vector var12 = result;
         return var12;
      } catch (Exception var10) {
         System.out.println("Exc in getListAP >>> " + var10.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static synchronized Vector getListSimpatdaOpenPhr(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";
      String var4 = "";

      try {
         sql = "SELECT sUser, sPassword, sInstansi, sNoId, sNama, jum_tagihan, sKet_1, sKet_2, sKet_3, sKet_4, sKet_5, sKet_6, sKet_7, sKet_8, sKet_9, npwpd  FROM view_simpatda ";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);
         ResultSet rs = dbrs.getResultSet();

         while(rs.next()) {
            Simpatda simpatda = new Simpatda();
            simpatda.setId(rs.getString("sNoId"));
            simpatda.setNpwpd(rs.getString("sKet_7"));
            simpatda.setNamaSimpatda(rs.getString("sNama"));
            simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
            simpatda.setInstansi(rs.getString("sInstansi"));
            simpatda.setAlamat(rs.getString("sKet_1"));
            simpatda.setBulanSimpatda(rs.getString("sKet_2"));
            simpatda.setTahunSimpatda(rs.getString("sKet_3"));
            simpatda.setPokok(rs.getString("sKet_4"));
            simpatda.setDenda(rs.getString("sKet_5"));
            simpatda.setKeterangan(rs.getString("sKet_6"));
            simpatda.setTanggalAwal(Formater.formatDate(rs.getDate("sKet_8"), "yyyy-MM-dd"));
            simpatda.setTanggalAkhir(Formater.formatDate(rs.getDate("sKet_9"), "yyyy-MM-dd"));
            result.add(simpatda);
         }

         rs.close();
         Vector var12 = result;
         return var12;
      } catch (Exception var10) {
         System.out.println("Exc in getListAP >>> " + var10.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static Vector getListSimpatdaPhrH(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";
      String var4 = "";

      try {
         sql = "SELECT sUser, sPassword, sInstansi, kode_id, nama, jumlah, alamat, bulan, tahun, tagihan_pajak, tagihan_denda, tagihan_admin,  npwpd_search, waktu, jenis_usaha, npwpd, jatuh_tempo  FROM view_simpatda ";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);
         ResultSet rs = dbrs.getResultSet();

         while(rs.next()) {
            Simpatda simpatda = new Simpatda();
            simpatda.setId(rs.getString("kode_id"));
            simpatda.setNpwpd(rs.getString("npwpd"));
            simpatda.setNamaSimpatda(rs.getString("nama"));
            simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
            simpatda.setInstansi(rs.getString("sInstansi"));
            simpatda.setAlamat(rs.getString("alamat"));
            simpatda.setBulanSimpatda(rs.getString("bulan"));
            simpatda.setTahunSimpatda(rs.getString("tahun"));
            simpatda.setPokok(rs.getString("tagihan_pajak"));
            simpatda.setDenda(rs.getString("tagihan_denda"));
            simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
            simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
            simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
            simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
            simpatda.setKeterangan("-");
            result.add(simpatda);
         }

         rs.close();
         Vector var12 = result;
         return var12;
      } catch (Exception var10) {
         System.out.println("Exc in getListAP >>> " + var10.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static Vector getListSimpatdaPhrHLengkap(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";
      String var4 = "";

      try {
         sql = "SELECT sUser, sPassword, sInstansi, kode_id, nama, jumlah, alamat, bulan, tahun, tagihan_pajak, tagihan_denda, tagihan_admin,  npwpd_search, waktu, jenis_usaha, npwpd, jatuh_tempo  FROM view_simpatda_lengkap ";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);
         ResultSet rs = dbrs.getResultSet();

         while(rs.next()) {
            Simpatda simpatda = new Simpatda();
            simpatda.setId(rs.getString("kode_id"));
            simpatda.setNpwpd(rs.getString("npwpd"));
            simpatda.setNamaSimpatda(rs.getString("nama"));
            simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
            simpatda.setInstansi(rs.getString("sInstansi"));
            simpatda.setAlamat(rs.getString("alamat"));
            simpatda.setBulanSimpatda(rs.getString("bulan"));
            simpatda.setTahunSimpatda(rs.getString("tahun"));
            simpatda.setPokok(rs.getString("tagihan_pajak"));
            simpatda.setDenda(rs.getString("tagihan_denda"));
            simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
            simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
            simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
            simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
            simpatda.setKeterangan("-");
            result.add(simpatda);
         }

         rs.close();
         Vector var12 = result;
         return var12;
      } catch (Exception var10) {
         System.out.println("Exc in getListAP >>> " + var10.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static Vector getListSimpatdaOpenPhrAuto(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";
      String var4 = "";

      try {
         sql = "SELECT sUser, sPassword, sInstansi, sNoId, sNama, jum_tagihan, sKet_1, sKet_2, sKet_3, sKet_4, sKet_5, sKet_6, sKet_7, sKet_8, sKet_9, npwpd  FROM view_simpatda_compare ";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);
         ResultSet rs = dbrs.getResultSet();

         while(rs.next()) {
            Simpatda simpatda = new Simpatda();
            simpatda.setId(rs.getString("sNoId"));
            simpatda.setNpwpd(rs.getString("sKet_7"));
            simpatda.setNamaSimpatda(rs.getString("sNama"));
            simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
            simpatda.setInstansi(rs.getString("sInstansi"));
            simpatda.setAlamat(rs.getString("sKet_1"));
            simpatda.setBulanSimpatda(rs.getString("sKet_2"));
            simpatda.setTahunSimpatda(rs.getString("sKet_3"));
            simpatda.setPokok(rs.getString("sKet_4"));
            simpatda.setDenda(rs.getString("sKet_5"));
            simpatda.setKeterangan(rs.getString("sKet_6"));
            simpatda.setTanggalAwal(Formater.formatDate(rs.getDate("sKet_8"), "yyyy-MM-dd"));
            simpatda.setTanggalAkhir(Formater.formatDate(rs.getDate("sKet_9"), "yyyy-MM-dd"));
            result.add(simpatda);
         }

         rs.close();
         Vector var12 = result;
         return var12;
      } catch (Exception var10) {
         System.out.println("Exc in getListAP >>> " + var10.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static Vector getListSimpatdaPhrHAuto(String where) {
      if (DTaxIntegrationManager.running) {
         return new Vector();
      } else {
         Vector result = new Vector(1, 1);
         DBResultSet dbrs = null;
         String sql = "";
         String var4 = "";

         try {
            sql = "SELECT sUser, sPassword, sInstansi, kode_id, nama, jumlah, alamat, bulan, tahun, tagihan_pajak, tagihan_denda, tagihan_admin,  npwpd_search, waktu, jenis_usaha, npwpd, jatuh_tempo  FROM view_simpatda_compare ";
            if (!where.equals("")) {
               sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while(rs.next()) {
               Simpatda simpatda = new Simpatda();
               simpatda.setId(rs.getString("kode_id"));
               simpatda.setNpwpd(rs.getString("npwpd"));
               simpatda.setNamaSimpatda(rs.getString("nama"));
               simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
               simpatda.setInstansi(rs.getString("sInstansi"));
               simpatda.setAlamat(rs.getString("alamat"));
               simpatda.setBulanSimpatda(rs.getString("bulan"));
               simpatda.setTahunSimpatda(rs.getString("tahun"));
               simpatda.setPokok(rs.getString("tagihan_pajak"));
               simpatda.setDenda(rs.getString("tagihan_denda"));
               simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
               simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
               simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
               simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
               simpatda.setKeterangan("-");
               result.add(simpatda);
            }

            rs.close();
            Vector var12 = result;
            return var12;
         } catch (Exception var10) {
            System.out.println("Exc in getListAP >>> " + var10.toString());
         } finally {
            DBResultSet.close(dbrs);
         }

         return new Vector();
      }
   }

   public static Vector getListSimpatdaAuto(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";
      String var4 = "";

      try {
         sql = "SELECT ID, replace(NAMA, '''', '') AS NAMA, JUMLAH, INSTANSI, MASA_PAJAK, TAHUN_PAJAK, ALAMAT, POKOK, DENDA, ID_KEY, NO_SPTPD  FROM VIEW_SIMPATDA_COMPARE ";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);
         ResultSet rs = dbrs.getResultSet();

         while(rs.next()) {
            Simpatda simpatda = new Simpatda();

            try {
               simpatda.setId(rs.getString("ID"));
               simpatda.setNpwpd(rs.getString("ID"));
               simpatda.setNamaSimpatda(rs.getString("NAMA"));
               simpatda.setJumlahPajakSimpatda(rs.getString("JUMLAH"));
               simpatda.setInstansi(rs.getString("INSTANSI"));
               simpatda.setAlamat(rs.getString("ALAMAT"));
               simpatda.setBulanSimpatda(rs.getString("MASA_PAJAK"));
               simpatda.setTahunSimpatda(rs.getString("TAHUN_PAJAK"));
               simpatda.setPokok(rs.getString("POKOK"));
               simpatda.setDenda(rs.getString("DENDA"));
               simpatda.setNoSspdSimpatda("NO_SPTPD");
               simpatda.setKeterangan(rs.getString("ID_KEY"));
               result.add(simpatda);
            } catch (Exception var12) {
            }
         }

         rs.close();
         Vector var15 = result;
         return var15;
      } catch (Exception var13) {
         System.out.println("Exc in getListAP >>> " + var13.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static Vector getListSimpatdaThread(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";
      String var4 = "";

      try {
         sql = "SELECT ID, replace(NAMA, '''', '') AS NAMA, JUMLAH, INSTANSI, MASA_PAJAK, TAHUN_PAJAK, ALAMAT, POKOK, DENDA, ID_KEY, NO_SPTPD FROM VIEW_SIMPATDA ";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); ++DTaxManagerPhr.countQuery) {
            Simpatda simpatda = new Simpatda();
            if (!DTaxManagerPhr.running) {
               Vector var7 = new Vector();
               return var7;
            }

            simpatda.setId(rs.getString("ID"));
            simpatda.setNpwpd(rs.getString("ID"));
            simpatda.setNamaSimpatda(rs.getString("NAMA"));
            simpatda.setJumlahPajakSimpatda(rs.getString("JUMLAH"));
            simpatda.setInstansi(rs.getString("INSTANSI"));
            simpatda.setAlamat(rs.getString("ALAMAT"));
            simpatda.setBulanSimpatda(rs.getString("MASA_PAJAK"));
            simpatda.setTahunSimpatda(rs.getString("TAHUN_PAJAK"));
            simpatda.setPokok(rs.getString("POKOK"));
            simpatda.setDenda(rs.getString("DENDA"));
            simpatda.setNoSspdSimpatda("NO_SPTPD");
            simpatda.setKeterangan(rs.getString("ID_KEY"));
            result.add(simpatda);
         }

         rs.close();
         Vector var13 = result;
         return var13;
      } catch (Exception var11) {
         System.out.println("Exc in getListAP >>> " + var11.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static Vector getListSimpatdaThreadOpenPhr(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";
      String var4 = "";

      try {
         sql = "SELECT sUser, sPassword, sInstansi, sNoId, sNama, jum_tagihan, sKet_1, sKet_2, sKet_3, sKet_4, sKet_5, sKet_6, sKet_7, sKet_8, sKet_9, npwpd  FROM view_simpatda";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); ++DTaxManagerPhr.countQuery) {
            Simpatda simpatda = new Simpatda();
            simpatda.setId(rs.getString("sNoId"));
            simpatda.setNpwpd(rs.getString("sKet_7"));
            simpatda.setNamaSimpatda(rs.getString("sNama"));
            simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
            simpatda.setInstansi(rs.getString("sInstansi"));
            simpatda.setAlamat(rs.getString("sKet_1"));
            simpatda.setBulanSimpatda(rs.getString("sKet_2"));
            simpatda.setTahunSimpatda(rs.getString("sKet_3"));
            simpatda.setPokok(rs.getString("sKet_4"));
            simpatda.setDenda(rs.getString("sKet_5"));
            simpatda.setKeterangan(rs.getString("sKet_6"));
            simpatda.setTanggalAwal(Formater.formatDate(rs.getDate("sKet_8"), "yyyy-MM-dd"));
            simpatda.setTanggalAkhir(Formater.formatDate(rs.getDate("sKet_9"), "yyyy-MM-dd"));
            result.add(simpatda);
         }

         rs.close();
         Vector var12 = result;
         return var12;
      } catch (Exception var10) {
         System.out.println("Exc in getListAP >>> " + var10.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static Vector getListSimpatdaThreadPhrH(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";
      String var4 = "";

      try {
         sql = "SELECT sUser, sPassword, sInstansi, kode_id, nama, jumlah, alamat, bulan, tahun, tagihan_pajak, tagihan_denda, tagihan_admin,  npwpd_search, waktu, jenis_usaha, npwpd, jatuh_tempo  FROM view_simpatda ";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); ++DTaxManagerPhr.countQuery) {
            Simpatda simpatda = new Simpatda();
            simpatda.setId(rs.getString("kode_id"));
            simpatda.setNpwpd(rs.getString("npwpd"));
            simpatda.setNamaSimpatda(rs.getString("nama"));
            simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
            simpatda.setInstansi(rs.getString("sInstansi"));
            simpatda.setAlamat(rs.getString("alamat"));
            simpatda.setBulanSimpatda(rs.getString("bulan"));
            simpatda.setTahunSimpatda(rs.getString("tahun"));
            simpatda.setPokok(rs.getString("tagihan_pajak"));
            simpatda.setDenda(rs.getString("tagihan_denda"));
            simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
            simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
            simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
            simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
            simpatda.setKeterangan("-");
            result.add(simpatda);
         }

         rs.close();
         Vector var12 = result;
         return var12;
      } catch (Exception var10) {
         System.out.println("Exc in getListAP >>> " + var10.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static Vector getListBphtbThread(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";
      String var4 = "";

      try {
         sql = "SELECT * FROM VIEW_BPHTB";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); ++DTaxManagerBphtb.countQuery) {
            BphtbIprotax bphtbIprotax = new BphtbIprotax();
            if (!DTaxManagerBphtb.running) {
               Vector var7 = new Vector();
               return var7;
            }

            bphtbIprotax.setNoId(rs.getString("NO_ID"));
            bphtbIprotax.setNama(rs.getString("NAMA"));
            bphtbIprotax.setJumTagihan(rs.getString("JUM_TAGIHAN"));
            bphtbIprotax.setsNoId(rs.getString("SNOID"));
            bphtbIprotax.setPpat(rs.getString("PPAT"));
            result.add(bphtbIprotax);
         }

         rs.close();
         Vector var13 = result;
         return var13;
      } catch (Exception var11) {
         System.out.println("Exc in getListAP >>> " + var11.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static Vector getListPBB(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";
      String var4 = "";

      try {
         sql = "SELECT * FROM VIEW_PBB";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);
         ResultSet rs = dbrs.getResultSet();

         while(rs.next()) {
            Pbb pbb = new Pbb();
            pbb.setId(rs.getString("NOP"));
            pbb.setNpwpd(rs.getString("NPWPD"));
            pbb.setNama(rs.getString("NAMA"));
            pbb.setInstansi(rs.getString("INSTANSI"));
            pbb.setJumlahTagihan(rs.getString("JUMLAH_TAGIHAN"));
            pbb.setAlamat(rs.getString("ALAMAT_WP"));
            pbb.setLetakObjectPajak(rs.getString("LETAK"));
            pbb.setTahun(rs.getString("TAHUN"));
            pbb.setTglJatuhTempo(rs.getString("JATUH_TEMPO"));
            String sLuasBumiSppt = rs.getString("LUAS_BUMI_SPPT");
            double luasBumiSppt = Double.valueOf(sLuasBumiSppt);
            pbb.setLuasBumi(Formater.formatNumber(luasBumiSppt, "#,###,##0"));
            String sLuasBgnSppt = rs.getString("LUAS_BNG_SPPT");
            double luasBgnSppt = Double.valueOf(sLuasBgnSppt);
            pbb.setLuasBangunan(Formater.formatNumber(luasBgnSppt, "#,###,##0"));
            String sNjopBumi = rs.getString("NJOP_BUMI_SPPT");
            double NjopBumi = Double.valueOf(sNjopBumi);
            pbb.setnJOPBumi(Formater.formatNumber(NjopBumi, "#,###,##0"));
            String sNjopBgn = rs.getString("NJOP_BNG_SPPT");
            double NjopBgn = Double.valueOf(sNjopBgn);
            pbb.setnJOPBangunan(Formater.formatNumber(NjopBgn, "#,###,##0"));
            String snJOPTKP = rs.getString("NJOPTKP_SPPT");
            double nJOPTKP = Double.valueOf(snJOPTKP);
            pbb.setnJOPTKP(Formater.formatNumber(nJOPTKP, "#,###,##0"));
//            pbb.setDenda(rs.getString("DENDA"));
            
             double jumlahTagihan = rs.getDouble("JUMLAH_TAGIHAN_MURNI");
             
             Date tglJatuhTempo = rs.getDate("TGL_JATUH_TEMPO_SPPT");
             Calendar startCalendar = Calendar.getInstance();
             Calendar endCalendar = Calendar.getInstance();
             startCalendar.setTime(tglJatuhTempo);
             int tunggakan = 0;
             int diffYear = 0;
             int diffMonth = 0;
             int typePembayaran = 0;
             double persentaseDenda = 0;
             diffYear = endCalendar.get(Calendar.YEAR) - startCalendar.get(Calendar.YEAR);
             diffMonth = diffYear * 12 + endCalendar.get(Calendar.MONTH) - startCalendar.get(Calendar.MONTH);

             if (diffMonth > 0) {
                 tunggakan = diffMonth;
             }
             if (tunggakan > 0) {
                 if (pbb.getTahun().equals("2023")) {
                     // Batasi tunggakan maksimal 24 bulan
                     int bulanTunggakan = Math.min(tunggakan, 24);

                     if (bulanTunggakan <= 18) {
                         persentaseDenda = bulanTunggakan * 0.02; // 2% per bulan
                     } else {
                         int bulanDenda2Persen = 18; // 2% untuk 18 bulan pertama
                         int bulanDenda1Persen = bulanTunggakan - 18; // 1% untuk sisa bulan

                         persentaseDenda = (bulanDenda2Persen * 0.02) + (bulanDenda1Persen * 0.01);
                     }
                 } else if (pbb.getTahun().equals("2024")) {
                     // Batasi tunggakan maksimal 24 bulan
                     int bulanTunggakan = Math.min(tunggakan, 24);

                     // Denda 1% per bulan
                     persentaseDenda = bulanTunggakan * 0.01; 
                 } else if (pbb.getTahun().equals("2025")){
                     int bulanTunggakan = Math.min(tunggakan, 24);
                     persentaseDenda = bulanTunggakan * 0.01;
                 }
                 else {
                    if (tunggakan > 24) {
                        persentaseDenda = 24.0 * (2.0 / 100.0);
                    } else {
                        persentaseDenda = tunggakan * (2.0 / 100.0);
                    }
                 }
             }
             double denda = 0;
             double jumlahPembayaran = rs.getDouble("PEMBAYARAN_MURNI");
             denda = Math.ceil(jumlahTagihan - jumlahPembayaran) * persentaseDenda;
             if (denda < 0) {
                 denda = 0;
             }
             pbb.setDenda(String.valueOf(denda));
//            pbb.setDenda(rs.getString("DENDA"));
             
            pbb.setPokok(rs.getString("POKOK"));
            if (AppSetting.USERNAME_PBB.equals("PBB_BANGLI")) {
               pbb.setNjkpSppt(rs.getDouble("NJKP_SPPT"));
               pbb.setTarifSppt(rs.getDouble("TARIF_SPPT"));
            } else {
               pbb.setFormula("(NJOP Bumi + NJOP Bangunan - NJOPTKP) X 0,1 Persen + Denda");
            }

            pbb.setTerbilang("");
            result.add(pbb);
         }

         rs.close();
         Vector var27 = result;
         return var27;
      } catch (Exception var25) {
         System.out.println("Exc in getListAP >>> " + var25.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static Vector getListPBBIprotax(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";
      String var4 = "";

      try {
         sql = "SELECT * FROM VIEW_PBB";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);
         ResultSet rs = dbrs.getResultSet();

         while(rs.next()) {
            Pbb pbb = new Pbb();
            pbb.setId(rs.getString("NOP"));
            pbb.setNpwpd(rs.getString("NPWPD"));
            pbb.setNama(rs.getString("NAMA"));
            pbb.setInstansi(rs.getString("INSTANSI"));
            pbb.setJumlahTagihan(rs.getString("JUMLAH_TAGIHAN"));
            pbb.setAlamat(rs.getString("ALAMAT_WP"));
            pbb.setLetakObjectPajak(rs.getString("LETAK"));
            pbb.setTahun(rs.getString("TAHUN"));
            pbb.setTglJatuhTempo(rs.getString("JATUH_TEMPO"));
            String sLuasBumiSppt = rs.getString("LUAS_BUMI_SPPT");
            double luasBumiSppt = Double.valueOf(sLuasBumiSppt);
            pbb.setLuasBumi(Formater.formatNumber(luasBumiSppt, "#,###,##0"));
            pbb.setDluasBumi(luasBumiSppt);
            String sLuasBgnSppt = rs.getString("LUAS_BNG_SPPT");
            double luasBgnSppt = Double.valueOf(sLuasBgnSppt);
            pbb.setLuasBangunan(Formater.formatNumber(luasBgnSppt, "#,###,##0"));
            pbb.setDluasBangunan(luasBgnSppt);
            String sNjopBumi = rs.getString("NJOP_BUMI_SPPT");
            double NjopBumi = Double.valueOf(sNjopBumi);
            pbb.setnJOPBumi(Formater.formatNumber(NjopBumi, "#,###,##0"));
            pbb.setDnJOPBumi(NjopBumi);
            String sNjopBgn = rs.getString("NJOP_BNG_SPPT");
            double NjopBgn = Double.valueOf(sNjopBgn);
            pbb.setnJOPBangunan(Formater.formatNumber(NjopBgn, "#,###,##0"));
            pbb.setDnJOPBangunan(NjopBgn);
            String snJOPTKP = rs.getString("NJOPTKP_SPPT");
            double nJOPTKP = Double.valueOf(snJOPTKP);
            pbb.setnJOPTKP(Formater.formatNumber(nJOPTKP, "#,###,##0"));
            pbb.setDnJOPTKP(nJOPTKP);
            //pbb.setDenda(rs.getString("DENDA"));
            
            double jumlahTagihan = rs.getDouble("JUMLAH_TAGIHAN_MURNI");
             Date tglJatuhTempo = rs.getDate("TGL_JATUH_TEMPO_SPPT");
             Calendar startCalendar = Calendar.getInstance();
             Calendar endCalendar = Calendar.getInstance();
             startCalendar.setTime(tglJatuhTempo);
             int tunggakan = 0;
             int diffYear = 0;
             int diffMonth = 0;
             int typePembayaran = 0;
             double persentaseDenda = 0;
             diffYear = endCalendar.get(Calendar.YEAR) - startCalendar.get(Calendar.YEAR);
             diffMonth = diffYear * 12 + endCalendar.get(Calendar.MONTH) - startCalendar.get(Calendar.MONTH);

             if (diffMonth > 0) {
                 tunggakan = diffMonth;
             }
             if (tunggakan > 0) {
                 if (pbb.getTahun().equals("2023")) {
                     // Batasi tunggakan maksimal 24 bulan
                     int bulanTunggakan = Math.min(tunggakan, 24);

                     if (bulanTunggakan <= 18) {
                         persentaseDenda = bulanTunggakan * 0.02; // 2% per bulan
                     } else {
                         int bulanDenda2Persen = 18; // 2% untuk 18 bulan pertama
                         int bulanDenda1Persen = bulanTunggakan - 18; // 1% untuk sisa bulan

                         persentaseDenda = (bulanDenda2Persen * 0.02) + (bulanDenda1Persen * 0.01);
                     }
                 } else if (pbb.getTahun().equals("2024")) {
                     // Batasi tunggakan maksimal 24 bulan
                     int bulanTunggakan = Math.min(tunggakan, 24);

                     // Denda 1% per bulan
                     persentaseDenda = bulanTunggakan * 0.01;
                 } else if (pbb.getTahun().equals("2025")){
                     
                     int bulanTunggakan = Math.min(tunggakan, 24);
                     persentaseDenda = bulanTunggakan * 0.01;
                 } else {
                    if (tunggakan > 24) {
                        persentaseDenda = 24.0 * (2.0 / 100.0);
                    } else {
                        persentaseDenda = tunggakan * (2.0 / 100.0);
                    }
                 }
             }
             double denda = 0;
             double jumlahPembayaran = rs.getDouble("PEMBAYARAN_MURNI");
             denda = Math.ceil(jumlahTagihan - jumlahPembayaran) * persentaseDenda;
             if (denda < 0) {
                 denda = 0;
             }
             pbb.setDenda(String.valueOf(denda));
            
            pbb.setPokok(rs.getString("POKOK"));
            if (AppSetting.USERNAME_PBB.equals("PBB_JEMBRANA")) {
               pbb.setNjkpSppt(rs.getDouble("NJKP_SPPT"));
               pbb.setTarifSppt(rs.getDouble("TARIF_SPPT"));
            } else {
               pbb.setFormula("(NJOP Bumi + NJOP Bangunan - NJOPTKP) X 0,1 Persen + Denda");
            }

            pbb.setTerbilang("");
            result.add(pbb);
         }

         rs.close();
         Vector var27 = result;
         return var27;
      } catch (Exception var25) {
         System.out.println("Exc in getListAP >>> " + var25.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static Vector getListPBBThread(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";
      String var4 = "";

      try {
         sql = "SELECT * FROM VIEW_PBB";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); ++DTaxManagerPbb.countQuery) {
            Pbb pbb = new Pbb();
            if (!DTaxManagerPbb.running) {
               Vector var7 = new Vector();
               return var7;
            }

            pbb.setId(rs.getString("NOP"));
            pbb.setNpwpd(rs.getString("NPWPD"));
            pbb.setNama(rs.getString("NAMA"));
            pbb.setInstansi(rs.getString("INSTANSI"));
            pbb.setJumlahTagihan(rs.getString("JUMLAH_TAGIHAN"));
            pbb.setAlamat(rs.getString("ALAMAT_WP"));
            pbb.setLetakObjectPajak(rs.getString("LETAK"));
            pbb.setTahun(rs.getString("TAHUN"));
            pbb.setTglJatuhTempo(rs.getString("JATUH_TEMPO"));
            pbb.setLuasBumi(rs.getString("LUAS_BUMI_SPPT"));
            pbb.setLuasBangunan(rs.getString("LUAS_BNG_SPPT"));
            pbb.setnJOPBumi(rs.getString("NJOP_BUMI_SPPT"));
            pbb.setnJOPBangunan(rs.getString("NJOP_BNG_SPPT"));
            pbb.setnJOPTKP(rs.getString("NJOPTKP_SPPT"));
            pbb.setDenda(rs.getString("DENDA"));
            pbb.setPokok(rs.getString("POKOK"));
            pbb.setFormula("(NJOP Bumi + NJOP Bangunan - NJOPTKP) X 0,1 Persen + Denda");
            pbb.setTerbilang("");
            result.add(pbb);
         }

         rs.close();
         Vector var13 = result;
         return var13;
      } catch (Exception var11) {
         System.out.println("Exc in getListAP >>> " + var11.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static Vector getListPBBThreadIProtax(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";
      String var4 = "";

      try {
         sql = "SELECT * FROM VIEW_PBB";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); ++DTaxManagerPbb.countQuery) {
            Pbb pbb = new Pbb();
            if (!DTaxManagerPbb.running) {
               Vector var39 = new Vector();
               return var39;
            }

            pbb.setId(rs.getString("NOP"));
            pbb.setNpwpd(rs.getString("NPWPD"));
            pbb.setNama(rs.getString("NAMA"));
            pbb.setInstansi(rs.getString("INSTANSI"));
            pbb.setJumlahTagihan(rs.getString("JUMLAH_TAGIHAN"));
            pbb.setAlamat(rs.getString("ALAMAT_WP"));
            pbb.setLetakObjectPajak(rs.getString("LETAK"));
            pbb.setTahun(rs.getString("TAHUN"));
            pbb.setTglJatuhTempo(rs.getString("JATUH_TEMPO"));
            String sLuasBumiSppt = rs.getString("LUAS_BUMI_SPPT");
            double luasBumiSppt = Double.valueOf(sLuasBumiSppt);
            pbb.setLuasBumi(Formater.formatNumber(luasBumiSppt, "#,###,##0"));
            String sLuasBgnSppt = rs.getString("LUAS_BNG_SPPT");
            double luasBgnSppt = Double.valueOf(sLuasBgnSppt);
            pbb.setLuasBangunan(Formater.formatNumber(luasBgnSppt, "#,###,##0"));
            String sNjopBumi = rs.getString("NJOP_BUMI_SPPT");
            double NjopBumi = Double.valueOf(sNjopBumi);
            pbb.setnJOPBumi(Formater.formatNumber(NjopBumi, "#,###,##0"));
            String sNjopBgn = rs.getString("NJOP_BNG_SPPT");
            double NjopBgn = Double.valueOf(sNjopBgn);
            pbb.setnJOPBangunan(Formater.formatNumber(NjopBgn, "#,###,##0"));
            String snJOPTKP = rs.getString("NJOPTKP_SPPT");
            double nJOPTKP = Double.valueOf(snJOPTKP);
            pbb.setnJOPTKP(Formater.formatNumber(nJOPTKP, "#,###,##0"));
            pbb.setDenda(rs.getString("DENDA"));
            pbb.setPokok(rs.getString("POKOK"));
            pbb.setFormula("(NJOP Bumi + NJOP Bangunan - NJOPTKP) X 0,1 Persen + Denda");
            pbb.setTerbilang("");
            double totPambayaran = SessPbbIprotax.PerhitunganPbbYangHarusDibayar(pbb.getId(), pbb.getTahun(), pbb.getJumlahTagihan());
            double denda = SessPbbIprotax.PerhitunganDenda(pbb.getId(), pbb.getTahun(), pbb.getTglJatuhTempo(), pbb.getJumlahTagihan(), totPambayaran);
            double ygHarusDibayar = totPambayaran + denda;

            try {
               pbb.setJumlahTagihan(String.valueOf(ygHarusDibayar));
            } catch (Exception var35) {
            }

            try {
               pbb.setDenda(Formater.formatNumber(denda, "#,###,##0"));
            } catch (Exception var34) {
            }

            pbb.setFormula("(" + pbb.getnJOPBumi() + " + " + pbb.getnJOPBangunan() + " - " + pbb.getnJOPTKP() + ") X " + pbb.getTarifSppt() * (pbb.getNjkpSppt() / 100.0D) + " % + " + pbb.getDenda());
            result.add(pbb);
         }

         rs.close();
         Vector var38 = result;
         return var38;
      } catch (Exception var36) {
         System.out.println("Exc in getListAP >>> " + var36.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static int countPBB(String where) {
      int checkHistory = 0;
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT COUNT(NAMA) FROM VIEW_PBB";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = rs.getInt(1)) {
         }

         rs.close();
         int var5 = checkHistory;
         return var5;
      } catch (Exception var9) {
         System.out.println("Exc in getListAP >>> " + var9.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static void deleteExc(String whereClause) throws DBException {
      DBResultSet dbrs = null;
      boolean var2 = false;

      try {
         String sql = "DELETE FROM LOG_HISTORY_TRANSAKSI";
         if (whereClause != null && whereClause.length() > 0) {
            sql = sql + " WHERE " + whereClause;
         }

         try {
            int var12 = DBHandler.execUpdate(sql);
         } catch (DBException var9) {
            var9.printStackTrace();
         } finally {
            DBResultSet.close((DBResultSet)dbrs);
         }
      } catch (Exception var11) {
         System.out.println("Err: delete item " + var11.toString());
      }

   }

   public static int countBPHTB(String where) {
      int checkHistory = 0;
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT COUNT(NO_ID) FROM VIEW_BPHTB";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = rs.getInt(1)) {
         }

         rs.close();
         int var5 = checkHistory;
         return var5;
      } catch (Exception var9) {
         System.out.println("Exc in getListAP >>> " + var9.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static int countPHR(String where) {
      int checkHistory = 0;
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT COUNT(ID) FROM VIEW_SIMPATDA";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = rs.getInt(1)) {
         }

         rs.close();
         int var5 = checkHistory;
         return var5;
      } catch (Exception var9) {
         System.out.println("Exc in getListAP >>> " + var9.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static int countPHROpenPHR(String where) {
      int checkHistory = 0;
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT COUNT(sNoId) FROM view_simpatda";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = rs.getInt(1)) {
         }

         rs.close();
         int var5 = checkHistory;
         return var5;
      } catch (Exception var9) {
         System.out.println("Exc in getListAP >>> " + var9.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static int countPHRPHRH(String where) {
      int checkHistory = 0;
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT COUNT(kode_id) FROM view_simpatda";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = rs.getInt(1)) {
         }

         rs.close();
         int var5 = checkHistory;
         return var5;
      } catch (Exception var9) {
         System.out.println("Exc in getListAP >>> " + var9.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static Vector getListBphtb(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";
      String var4 = "";

      try {
         sql = "SELECT * FROM VIEW_BPHTB";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);
         ResultSet rs = dbrs.getResultSet();

         while(rs.next()) {
            Bphtb bphtb = new Bphtb();
            bphtb.setId(rs.getString("ID"));
            bphtb.setNama(rs.getString("NAMA"));
            bphtb.setJumlahTagihan(rs.getString("JUMLAH"));
            bphtb.setNop(rs.getString("NOP"));
            bphtb.setInstansi(rs.getString("INSTANSI"));
            bphtb.setPokok(rs.getString("POKOK"));
            bphtb.setDenda(rs.getString("DENDA"));
            bphtb.setLetakObjectPajak(rs.getString("ALAMAT"));
            result.add(bphtb);
         }

         rs.close();
         Vector var12 = result;
         return var12;
      } catch (Exception var10) {
         System.out.println("Exc in getListAP >>> " + var10.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static Vector getListBphtbIprotax(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";
      String var4 = "";

      try {
         sql = "SELECT * FROM VIEW_BPHTB";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);
         ResultSet rs = dbrs.getResultSet();

         while(rs.next()) {
            BphtbIprotax bphtbIprotax = new BphtbIprotax();
            bphtbIprotax.setNoId(rs.getString("NO_ID"));
            bphtbIprotax.setNama(rs.getString("NAMA"));
            bphtbIprotax.setJumTagihan(rs.getString("JUM_TAGIHAN"));
            bphtbIprotax.setsNoId(rs.getString("SNOID"));
            bphtbIprotax.setPpat(rs.getString("PPAT"));
            result.add(bphtbIprotax);
         }

         rs.close();
         Vector var12 = result;
         return var12;
      } catch (Exception var10) {
         System.out.println("Exc in getListAP >>> " + var10.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static Vector getListAutoBphtb(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";
      String var4 = "";

      try {
         sql = "SELECT * FROM VIEW_BPHTB_COMPARE";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);
         ResultSet rs = dbrs.getResultSet();

         while(rs.next()) {
            Bphtb bphtb = new Bphtb();
            bphtb.setId(rs.getString("ID"));
            bphtb.setNama(rs.getString("NAMA"));
            bphtb.setJumlahTagihan(rs.getString("JUMLAH"));
            bphtb.setNop(rs.getString("NOP"));
            bphtb.setInstansi(rs.getString("INSTANSI"));
            bphtb.setPokok(rs.getString("POKOK"));
            bphtb.setDenda(rs.getString("DENDA"));
            bphtb.setLetakObjectPajak(rs.getString("ALAMAT"));
            result.add(bphtb);
         }

         rs.close();
         Vector var12 = result;
         return var12;
      } catch (Exception var10) {
         System.out.println("Exc in getListAP >>> " + var10.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static Vector getListRetribusi(String where) {
      Vector result = new Vector(1, 1);
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT * FROM VIEW_RETRIBUSI";
         if (!where.equals("")) {
            sql = sql + where;
         }

         dbrs = DBHandler.execQueryResult(sql);
         ResultSet rs = dbrs.getResultSet();

         while(rs.next()) {
            Retribusi retribusi = new Retribusi();
            retribusi.setNoRekening(rs.getString("ID"));
            retribusi.setNama(rs.getString("NAMA"));
            retribusi.setJumlahTagihan(rs.getString("JUMLAH"));
            retribusi.setTanggalPenerimaan(rs.getString("TGL_RETRIBUSI"));
            retribusi.setInstansi(rs.getString("INSTANSI"));
            retribusi.setTahun(rs.getString("TAHUN"));
            retribusi.setBulan(rs.getString("BULAN"));
            retribusi.setTanggal(rs.getString("TANGGAL"));
            retribusi.setPokok(rs.getString("POKOK"));
            retribusi.setDenda(rs.getString("DENDA"));
            retribusi.setIdKey(rs.getString("ID_KEY"));
            result.add(retribusi);
         }

         rs.close();
         Vector var11 = result;
         return var11;
      } catch (Exception var9) {
         System.out.println("Exc in getListAP >>> " + var9.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return new Vector();
   }

   public static boolean check(String npwd, String tahun, String tagihan, String bulan, String instansi) {
      boolean checkHistory = false;
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT * FROM LOG_HISTORY_TRANSAKSI WHERE " + PstLogHistoryTransaksi.fieldNames[2] + "='" + npwd + "' AND " + PstLogHistoryTransaksi.fieldNames[1] + "='" + instansi + "' AND " + PstLogHistoryTransaksi.fieldNames[4] + "!=" + tagihan;
         if (tahun.equals("")) {
            sql = sql + " AND " + PstLogHistoryTransaksi.fieldNames[6] + "='" + tahun + "'";
         }

         if (bulan.equals("")) {
            sql = sql + " AND " + PstLogHistoryTransaksi.fieldNames[7] + "='" + bulan + "'";
         }

         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = true) {
         }

         rs.close();
         boolean var9 = checkHistory;
         return var9;
      } catch (Exception var13) {
         System.out.println("Exc in getListAP >>> " + var13.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static boolean checkHistoryRetribusi(String npwd, String tahun, String bulan, String tanggal) {
      boolean checkHistory = false;
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT * FROM LOG_HISTORY_TRANSAKSI WHERE " + PstLogHistoryTransaksi.fieldNames[2] + "='" + npwd + "' AND " + PstLogHistoryTransaksi.fieldNames[9] + "='" + tanggal + "'";
         if (tahun.equals("")) {
            sql = sql + " AND " + PstLogHistoryTransaksi.fieldNames[6] + "='" + tahun + "'";
         }

         if (bulan.equals("")) {
            sql = sql + " AND " + PstLogHistoryTransaksi.fieldNames[7] + "='" + bulan + "'";
         }

         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = true) {
         }

         rs.close();
         boolean var8 = checkHistory;
         return var8;
      } catch (Exception var12) {
         System.out.println("Exc in getListAP >>> " + var12.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static boolean checkPaymentPhr(String idPayment) {
      boolean checkHistory = true;
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT * FROM PEMBAYARAN_SIMPATDA_BANK WHERE " + PstPaymentPhr.fieldNames[8] + "='" + idPayment + "'";
         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = false) {
         }

         rs.close();
         boolean var5 = checkHistory;
         return var5;
      } catch (Exception var9) {
         System.out.println("Exc in getListAP >>> " + var9.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static boolean checkPaymentPhrOpenPhr(String idPayment) {
      boolean checkHistory = true;
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT * FROM integrasi_pembayaran_phr_bank WHERE " + PstPaymentPhrforOpenPhr.fieldNames[1] + "='" + idPayment + "'";
         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = false) {
         }

         rs.close();
         boolean var5 = checkHistory;
         return var5;
      } catch (Exception var9) {
         System.out.println("Exc in getListAP >>> " + var9.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static synchronized boolean checkPaymentPhrForPhrH(String idPayment) {
      boolean checkHistory = true;
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT * FROM integrasi_pembayaran_phr_bank WHERE " + PstPaymentPhrforOpenPhr.fieldNames[1] + "='" + idPayment + "'";
         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = false) {
         }

         rs.close();
         boolean var5 = checkHistory;
         return var5;
      } catch (Exception var9) {
         System.out.println("Exc in getListAP >>> " + var9.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static String checkKeyId(String Npwpd, String tahun, String masaPajak, double tagihan) {
      String checkHistory = "AAAaO4AAFAACmClAAJ";
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT ID_KEY FROM VIEW_SIMPATDA WHERE ID='" + Npwpd + "' AND MASA_PAJAK='" + masaPajak + "' AND TAHUN_PAJAK='" + tahun + "' AND JUMLAH='" + tagihan + "'";
         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = rs.getString(1)) {
         }

         rs.close();
         String var9 = checkHistory;
         return var9;
      } catch (Exception var13) {
         System.out.println("Exc in getListAP >>> " + var13.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static String checkKeyIdBphtb(String Npwpd, String tahun, String masaPajak, double tagihan) {
      String checkHistory = "";
      DBResultSet dbrs = null;
      String sql = "1";

      try {
         sql = "SELECT ID_KEY FROM VIEW_BPHTB WHERE ID='" + Npwpd + "'";
         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = rs.getString(1)) {
         }

         rs.close();
         String var9 = checkHistory;
         return var9;
      } catch (Exception var13) {
         System.out.println("Exc in getListAP >>> " + var13.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static String checkKeyIdPbb(String Npwpd, String tahun, String masaPajak, double tagihan) {
      String checkHistory = "1";
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT ID_KEY FROM VIEW_PBB WHERE NOP='" + Npwpd + "' AND TAHUN='" + tahun + "'";
         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = rs.getString(1)) {
         }

         rs.close();
         String var9 = checkHistory;
         return var9;
      } catch (Exception var13) {
         System.out.println("Exc in getListAP >>> " + var13.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static String checkKeyIdRetribusi(String Npwpd, String tahun, String bulan, String tanggal) {
      String checkHistory = "AAAaO4AAFAACmClAAJ";
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT ID_KEY FROM LOG_HISTORY_TRANSAKSI WHERE ID='" + Npwpd + "' AND TAHUN='" + tahun + "' AND BULAN='" + bulan + "' AND TANGGAL='" + tanggal + "'";
         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = rs.getString(1)) {
         }

         rs.close();
         String var8 = checkHistory;
         return var8;
      } catch (Exception var12) {
         System.out.println("Exc in getListAP >>> " + var12.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static String updateStatusRaversal(String Npwpd, String tahun, String masaPajak, double tagihan) {
      String checkHistory = "";
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = " UPDATE PEMBAYARAN_SIMPATDA_BANK SET STATUS_REVERSAL='1' WHERE NPWPD='" + Npwpd + "' AND MASA_PAJAK='" + masaPajak + "' AND TAHUN_PAJAK='" + tahun + "' AND JUMLAH='" + tagihan + "'";

         try {
            DBHandler.execUpdate(sql);
         } catch (Exception var13) {
         }
      } catch (Exception var14) {
         System.out.println("Exc in getListAP >>> " + var14.toString());
      } finally {
         DBResultSet.close((DBResultSet)dbrs);
      }

      return checkHistory;
   }

   public static String updateStatusRaversalPhrAll(String Npwpd, String tahun, String masaPajak, double tagihan) {
      String checkHistory = "";
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = " UPDATE PEMBAYARAN_SIMPATDA_BANK_ALL SET STATUS_REVERSAL='1' WHERE NPWPD='" + Npwpd + "' AND MASA_PAJAK='" + masaPajak + "' AND TAHUN_PAJAK='" + tahun + "' AND JUMLAH='" + tagihan + "'";

         try {
            DBHandler.execUpdate(sql);
         } catch (Exception var13) {
         }
      } catch (Exception var14) {
         System.out.println("Exc in getListAP >>> " + var14.toString());
      } finally {
         DBResultSet.close((DBResultSet)dbrs);
      }

      return checkHistory;
   }

   public static String updateStatusRaversalOpenPhr(String noId) {
      String checkHistory = "";
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = " UPDATE integrasi_pembayaran_phr_bank SET STS_REVERSAL='1' WHERE NO_ID='" + noId + "'";

         try {
            DBHandler.execUpdate(sql);
         } catch (Exception var9) {
         }
      } catch (Exception var10) {
         System.out.println("Exc in getListAP >>> " + var10.toString());
      } finally {
         DBResultSet.close((DBResultSet)dbrs);
      }

      return checkHistory;
   }

   public static String updateStatusRaversalPhrH(String noId) {
      String checkHistory = "";
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = " UPDATE integrasi_pembayaran_phr_bank SET STS_REVERSAL='1' WHERE NO_ID='" + noId + "'";

         try {
            DBHandler.execUpdate(sql);
         } catch (Exception var9) {
         }
      } catch (Exception var10) {
         System.out.println("Exc in getListAP >>> " + var10.toString());
      } finally {
         DBResultSet.close((DBResultSet)dbrs);
      }

      return checkHistory;
   }

   public static String updateStatusRaversalBphtb(String Npwpd, String tahun, String masaPajak, double tagihan) {
      String checkHistory = "";
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = " UPDATE PEMBAYARAN_BPHTB_BANK SET STATUS='1' WHERE NO_TIB='" + Npwpd + "'";

         try {
            DBHandler.execUpdate(sql);
         } catch (Exception var13) {
         }
      } catch (Exception var14) {
         System.out.println("Exc in getListAP >>> " + var14.toString());
      } finally {
         DBResultSet.close((DBResultSet)dbrs);
      }

      return checkHistory;
   }

   public static String updateStatusRaversalPbb(String Npwpd, String tahun, String masaPajak, double tagihan) {
      String checkHistory = "";
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = " UPDATE PEMBAYARAN_SPPT_BANK SET STATUS='1' WHERE NOP='" + Npwpd + "' AND THN_PAJAK_SPPT='" + tahun + "'";

         try {
            DBHandler.execUpdate(sql);
         } catch (Exception var13) {
         }
      } catch (Exception var14) {
         System.out.println("Exc in getListAP >>> " + var14.toString());
      } finally {
         DBResultSet.close((DBResultSet)dbrs);
      }

      return checkHistory;
   }

   public static String updateStatusRaversalRetribusi(String Npwpd, String tahun, String masaPajak, double tagihan) {
      String checkHistory = "";
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = " UPDATE PEMBAYARAN_RETRIBUSI_BANK SET STATUS_REVERSAL='1' WHERE NPWRD='" + Npwpd + "' AND TGL_SSPD='" + tahun + "' AND JUMLAH='" + tagihan + "'";

         try {
            DBHandler.execUpdate(sql);
         } catch (Exception var13) {
         }
      } catch (Exception var14) {
         System.out.println("Exc in getListAP >>> " + var14.toString());
      } finally {
         DBResultSet.close((DBResultSet)dbrs);
      }

      return checkHistory;
   }

   public static boolean checkPaymentPBB(String idPayment) {
      boolean checkHistory = true;
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT * FROM PEMBAYARAN_SPPT_BANK WHERE " + PstPaymentPbb.fieldNames[20] + "='" + idPayment + "'";
         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = false) {
         }

         rs.close();
         boolean var5 = checkHistory;
         return var5;
      } catch (Exception var9) {
         System.out.println("Exc in getListAP >>> " + var9.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static boolean checkPaymentBphtb(String idPayment) {
      boolean checkHistory = true;
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT * FROM IPROTAXBPHTB.PEMBAYARAN_BPHTB WHERE " + PstPaymentBphtbIprotax.fieldNames[25] + "='" + idPayment + "'";
         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = false) {
         }

         rs.close();
         boolean var5 = checkHistory;
         return var5;
      } catch (Exception var9) {
         System.out.println("Exc in getListAP >>> " + var9.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static boolean checkPaymentBphtbReversal(String idPayment) {
      boolean checkHistory = true;
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT * FROM IPROTAXBPHTB.PEMBAYARAN_BPHTB_REVERSAL WHERE " + PstPaymentBphtbIprotax.fieldNames[25] + "='" + idPayment + "'";
         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = false) {
         }

         rs.close();
         boolean var5 = checkHistory;
         return var5;
      } catch (Exception var9) {
         System.out.println("Exc in getListAP >>> " + var9.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static boolean checkPaymentBphtbIprotax(String idPayment) {
      boolean checkHistory = true;
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT * FROM IPROTAXBPHTB.PEMBAYARAN_BPHTB WHERE " + PstPaymentBphtb.fieldNames[3] + "='" + idPayment + "'";
         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = false) {
         }

         rs.close();
         boolean var5 = checkHistory;
         return var5;
      } catch (Exception var9) {
         System.out.println("Exc in getListAP >>> " + var9.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static boolean checkPaymentRetribusi(String idPayment) {
      boolean checkHistory = true;
      DBResultSet dbrs = null;
      String sql = "";

      try {
         sql = "SELECT * FROM PEMBAYARAN_RETRIBUSI_BANK WHERE " + PstPaymentRetribusi.fieldNames[1] + "='" + idPayment + "'";
         dbrs = DBHandler.execQueryResult(sql);

         ResultSet rs;
         for(rs = dbrs.getResultSet(); rs.next(); checkHistory = false) {
         }

         rs.close();
         boolean var5 = checkHistory;
         return var5;
      } catch (Exception var9) {
         System.out.println("Exc in getListAP >>> " + var9.toString());
      } finally {
         DBResultSet.close(dbrs);
      }

      return checkHistory;
   }

   public static boolean insertPaymentPbbRaversalIprotax(PaymentBphtbIprotax paymentBphtbIprotax) {
      boolean checkHistory = true;
      String var2 = "";

      try {
         try {
            PaymentBphtbRaversalIprotax entPaymentBphtbRaversalIprotax = new PaymentBphtbRaversalIprotax();
            entPaymentBphtbRaversalIprotax.setKdProvinsi(paymentBphtbIprotax.getKdProvinsi());
            entPaymentBphtbRaversalIprotax.setKdDati2(paymentBphtbIprotax.getKdDati2());
            entPaymentBphtbRaversalIprotax.setThbBphtb(paymentBphtbIprotax.getThbBphtb());
            entPaymentBphtbRaversalIprotax.setBlnBphtb(paymentBphtbIprotax.getBlnBphtb());
            entPaymentBphtbRaversalIprotax.setTglBphtb(paymentBphtbIprotax.getTglBphtb());
            entPaymentBphtbRaversalIprotax.setNoUrutBphtb(paymentBphtbIprotax.getNoUrutBphtb());
            entPaymentBphtbRaversalIprotax.setIndeksBphtb(paymentBphtbIprotax.getIndeksBphtb());
            entPaymentBphtbRaversalIprotax.setNoTransaksiBayar(paymentBphtbIprotax.getNoTransBayar());
            entPaymentBphtbRaversalIprotax.setKdPejabat(paymentBphtbIprotax.getKdPejabat());
            entPaymentBphtbRaversalIprotax.setKdBankTunggal(paymentBphtbIprotax.getKdBankTunggal());
            entPaymentBphtbRaversalIprotax.setKdBankPersepsi(paymentBphtbIprotax.getKdBankPersepsi());
            entPaymentBphtbRaversalIprotax.setKdTp(paymentBphtbIprotax.getKdTp());
            entPaymentBphtbRaversalIprotax.setTglPembayaran(paymentBphtbIprotax.getTglPembayaranReal());
            entPaymentBphtbRaversalIprotax.setNamaWP(paymentBphtbIprotax.getNamaWP());
            entPaymentBphtbRaversalIprotax.setNmPenyetor(paymentBphtbIprotax.getNmPenyetor());
            entPaymentBphtbRaversalIprotax.setBphtbKurangBayar(paymentBphtbIprotax.getBphtbKurangBayar());
            entPaymentBphtbRaversalIprotax.setBphtbSdhBayar(paymentBphtbIprotax.getBphtbSdhBayar());
            entPaymentBphtbRaversalIprotax.setKdKecamatanOp(paymentBphtbIprotax.getKdKecamatanOp());
            entPaymentBphtbRaversalIprotax.setKdKelurahanOp(paymentBphtbIprotax.getKdKelurahanOp());
            entPaymentBphtbRaversalIprotax.setKdBlokOp(paymentBphtbIprotax.getKdBlokOp());
            entPaymentBphtbRaversalIprotax.setNoUrutOp(paymentBphtbIprotax.getNoUrutOp());
            entPaymentBphtbRaversalIprotax.setKdJnsOp(paymentBphtbIprotax.getKdJnsOp());
            entPaymentBphtbRaversalIprotax.setKetReversalByr("Payment Cancellation by Interkoneksi");
            entPaymentBphtbRaversalIprotax.setTglReversalByr(paymentBphtbIprotax.getTglPembayaran());
            entPaymentBphtbRaversalIprotax.setUserBankRekam(paymentBphtbIprotax.getUserBankRekam());
            entPaymentBphtbRaversalIprotax.setUserBankReversal("Interkoneksi");
            entPaymentBphtbRaversalIprotax.setKdSumberData(paymentBphtbIprotax.getKdSumberData());
            entPaymentBphtbRaversalIprotax.setNoTransBayarBank(paymentBphtbIprotax.getNoTransaksiBayarBank());
            long var4 = PstPaymentBphtbRaversalIprotax.insertExc(entPaymentBphtbRaversalIprotax);
         } catch (Exception var9) {
            System.out.println("Exc in getListAP >>> " + var9.toString());
         }

         return checkHistory;
      } finally {
         ;
      }
   }
}
   
