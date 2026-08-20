
import java.net.URL;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Asus
 */
public class api {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)  throws IOException{
        try {
            Map<String,Object> params = new LinkedHashMap<>();
            params.put("tahun", "2020");
            params.put("jenis_pajak", "1101");
            
            StringBuilder postData = new StringBuilder();
            for (Map.Entry<String,Object> param : params.entrySet()) {
                if (postData.length() != 0) postData.append('&');
                postData.append(param.getKey());
                postData.append('=');
                postData.append(param.getValue());
            }
            
            URL urlForGetRequest = new URL("http://36.94.200.157:3407/api/InquiryByTahun?tahun=2024");
            String readLine = null;
            HttpURLConnection conection = (HttpURLConnection) urlForGetRequest.openConnection();
            conection.setRequestMethod("GET");
            conection.setRequestProperty("Authorization", "Bearer eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJpZCI6IjEiLCJzZXNzaW9uX2lkIjoiODE4ODI0MTctMmNmZi00MzY5LWI0MzYtMjZmZTI4YmFkOTg3IiwiaWF0IjoxNjUyMzMyOTA4LCJleHAiOjE2NTI0MTkzMDh9.HxTDklFntlt7InH3y8Ue3syYZ0Yu3zza8cfK3eSeE9aO2m48ABx5uGXNoV_3x9i4swbaFeRLPJHyuCBPT4sSVyNx-GXmug-oawhIsOmpmoJ1muOx_VY0KGMWKx9XhCHgOAmqWgLijAvVulhHgi3WBzjccXmlnwxL8PRn1YssmPo"); // set userId its a sample here
            
//            conection.setDoOutput(true);
//            
//            OutputStream outputStream = conection.getOutputStream();
//            outputStream.write(postData.toString().getBytes());
//            outputStream.flush();
//            outputStream.close(); 
            
            int responseCode = conection.getResponseCode();
            StringBuilder result = new StringBuilder(); 
            try (BufferedReader reader = new BufferedReader(
                        new InputStreamReader(conection.getInputStream()))) {
                for (String line; (line = reader.readLine()) != null; ) {
                    result.append(line);
                }
            }
            
            
            System.out.println(responseCode);
            System.out.println(result);
        } catch (Exception e) {
        }
    }
    
}
