package Server_speedtest;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server_speedtest {
	public static void main(String[] args) {
		try {
			DatagramSocket server = new DatagramSocket(2000);
			Set<String> clientsList = ConcurrentHashMap.newKeySet();
			
			System.out.println("running.......");
			
			new Thread(()->{
				byte[] receiveData = new byte[1024];
				while(true) {
					try {
						DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
						server.receive(receivePacket);
//						String data = new String(receivePacket.getData(), 0, receivePacket.getLength());
//						System.out.println(data);
						String clientKey = receivePacket.getAddress().getHostAddress() + ":" +receivePacket.getPort();
						clientsList.add(clientKey);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
				}
				
			}).start();
			
			
			ExecutorService pool = Executors.newFixedThreadPool(10);
			
			while(true) { 
				for (String string : clientsList) {
					//System.out.println(string);
					pool.execute(()->{
						
						try {
							String[] client = string.split(":");
							InetAddress addressClient;
							addressClient = InetAddress.getByName(client[0]);
							int portClient = Integer.parseInt(client[1]);
							
							
							String fileURL = "https://storage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4";
							int limit = 10000;// 10 giây phải ra kết quả
							long start = System.currentTimeMillis();
							int count = 1;
							
							URL url = new URL(fileURL);
							URLConnection connect = url.openConnection();
							
							BufferedInputStream in = new BufferedInputStream(connect.getInputStream());
							byte[] bufer = new byte[4096];
							
							int read;
							long totalread = 0;
							while((read = in.read(bufer)) !=-1) {
								totalread += read;
								//System.out.println(totalread);
								
								if((System.currentTimeMillis() - start) >= 2000 && count ==1) {
									count++;
									break;
								}
								if((System.currentTimeMillis() - start) >= limit) {
									break;
								}
							}
							long end = System.currentTimeMillis();
							double timeTaken = (end - start)/1000;
							
							double speedMbps = ((totalread * 8) / (1024 * 1024)) / timeTaken;// bit nên x8
							
							
							
							
							String data = String.format("%.1f", speedMbps);
							byte[] buffer = data.getBytes();
							DatagramPacket sendata = new DatagramPacket(buffer, buffer.length, addressClient, portClient);
							server.send(sendata);
						} catch (UnknownHostException e) {
							e.printStackTrace();
						}catch (IOException e2) {
							e2.printStackTrace();
						}
						
					});
					
					
					
				}
				try {
					if(clientsList.isEmpty()) {
						Thread.sleep(3000);
					}else {
						Thread.sleep(10000);
					}
					
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
//			while(true) {
//				DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
//			
//				server.receive(receivePacket);
//			
//				String data = new String(receivePacket.getData(), 0,receivePacket.getLength() );
//				System.out.println(data);
//				System.out.println(receivePacket.getPort());
//			}
		} catch (SocketException e) {
			e.printStackTrace();
		}catch (IOException e2) {
			
		}
	}
}
