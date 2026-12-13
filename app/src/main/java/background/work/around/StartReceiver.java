package background.work.around;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.widget.Toast;

public class StartReceiver extends BroadcastReceiver {

    private static final ServiceConnection connection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {

        }

        @Override
        public void onServiceDisconnected(ComponentName name) {

        }
    };

    @Override
    public void onReceive(Context context, Intent intent) {
     
        final PendingResult pendingResult = goAsync();

        new Thread(() -> {
            try {
                Context appContext = context.getApplicationContext();
                Intent HelperServiceIntent = new Intent(appContext, HelperService.class);
                Intent RiderServiceIntent = new Intent(appContext, Class.forName("background.work.around.RiderService"));                
                try {
                    appContext.bindService(HelperServiceIntent, connection, Context.BIND_AUTO_CREATE | Context.BIND_IMPORTANT);
                } catch (Throwable t0) {}                
                try {
                    appContext.startForegroundService(RiderServiceIntent);
                } catch (Throwable t) {}
                Thread.sleep(3_000);
            } catch (Throwable e) {
              android.os.SystemClock.sleep(2_300);               
            } finally {
                pendingResult.finish();
            }
        }).start();
    }
}
