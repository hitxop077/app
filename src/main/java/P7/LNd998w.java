package P7;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class LNd998w implements MY3jR {
    public SharedPreferences eszJ2B0a;

    public LNd998w(Context context) {
        this.eszJ2B0a = context.getSharedPreferences("com.instacart.library.truetime.shared_preferences", 0);
    }

    @Override // P7.MY3jR
    public void aXYSYCVY(String str, long j10) {
        this.eszJ2B0a.edit().putLong(str, j10).apply();
    }

    @Override // P7.MY3jR
    public long eszJ2B0a(String str, long j10) {
        return this.eszJ2B0a.getLong(str, j10);
    }
}
