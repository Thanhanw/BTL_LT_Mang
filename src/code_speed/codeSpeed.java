package code_speed;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

public class codeSpeed {
public static void main(String[] args) {
	//https://storage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4
	//url file test
	
	
	
	
	
	
	try {
		String fileURL = "https://storage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4";
		int limit = 5000;// 5 giây phải ra kết quả
		long start = System.currentTimeMillis();
		
		URL url = new URL(fileURL);
		URLConnection connect = url.openConnection();
		
		BufferedInputStream in = new BufferedInputStream(connect.getInputStream());
		byte[] bufer = new byte[4096];
		
		int read;
		long totalread = 0;
		while((read = in.read(bufer)) !=-1) {
			totalread += read;
			//System.out.println(totalread);
			
			if((System.currentTimeMillis() - start) >= limit) {
				break;
			}
		}
		long end = System.currentTimeMillis();
		double timeTaken = (end - start)/1000;
		
		double speedMbps = ((totalread * 8) / (1024 * 1024)) / timeTaken;// bit nên x8
		
		
		System.out.println(speedMbps);
		
		
	} catch (MalformedURLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}catch (IOException e2) {
		// TODO Auto-generated catch block
		e2.printStackTrace();
	}
	 
	
	
	
	
}
}
