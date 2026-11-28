package a4dh7ol;

import Oa.zP.COsHXoE;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w extends IllegalStateException {
    private LNd998w(String str, Throwable th2) {
        super(str, th2);
    }

    public static IllegalStateException of(Task<?> task) {
        String strConcat;
        if (!task.rJCQt16()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excUTIfLNK0 = task.uTIfLNK0();
        if (excUTIfLNK0 != null) {
            strConcat = "failure";
        } else if (task.jAM6dcNA()) {
            strConcat = "result ".concat(String.valueOf(task.uYRSwDm()));
        } else if (task.mTWLV()) {
            strConcat = "cancellation";
        } else {
            strConcat = "unknown issue";
        }
        return new LNd998w(COsHXoE.xKTwNE.concat(strConcat), excUTIfLNK0);
    }
}
