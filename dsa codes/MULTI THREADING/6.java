public class Main6 {
public static void main(String[] args) {
String[] urls = {"http://example.com","http://example.org","http://example.net"};
Thread[] ts = new Thread[urls.length];
for(int i=0;i<urls.length;i++){
final String url=urls[i];
ts[i]=new Thread(new Runnable(){public void run(){try{Thread.sleep(100);System.out.println("Fetched: "+url);}catch(Exception e){}}});
ts[i].start();
}
for(Thread t:ts) try{t.join();}catch(Exception e){}
}
}