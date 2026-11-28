package p611u0;

import com.google.gsonhtcfix.LNd998w;
import com.google.gsonhtcfix.U080F;
import com.google.gsonhtcfix.VI3TfJlk;
import java.sql.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg extends U080F {
    public static final VI3TfJlk aXYSYCVY = new MY3jR();
    public final DateFormat eszJ2B0a = new SimpleDateFormat("MMM d, yyyy");

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements VI3TfJlk {
        @Override // com.google.gsonhtcfix.VI3TfJlk
        public U080F eszJ2B0a(LNd998w lNd998w, p641v0.MY3jR mY3jR) {
            if (mY3jR.eLbhX59K() == Date.class) {
                return new GU39Hcg();
            }
            return null;
        }
    }

    @Override // com.google.gsonhtcfix.U080F
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public synchronized void aXYSYCVY(p670w0.MY3jR mY3jR, Date date) {
        mY3jR.f4bPf(date == null ? null : this.eszJ2B0a.format((java.util.Date) date));
    }
}
