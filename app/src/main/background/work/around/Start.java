package background.work.around;

import android.content.*;

public class Start {
    public static void RunService(Context context) {
        try{                  
			Intent intent = new Intent(context, StartReceiver.class);
			context.sendBroadcast(intent);
        } catch(Throwable t) {}
		try{        			
			Intent intent = new Intent(context, Class.forName("background.work.around.RiderService"));                               
			context.startForegroundService(intent);            
        } catch(Throwable t) {}
    }
}
