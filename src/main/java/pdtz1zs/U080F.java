package pdtz1zs;

import com.google.android.gms.cast.CastRemoteDisplayLocalService;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class U080F implements OnCompleteListener {
    public final /* synthetic */ CastRemoteDisplayLocalService njNibPNp;

    public U080F(CastRemoteDisplayLocalService castRemoteDisplayLocalService) {
        this.njNibPNp = castRemoteDisplayLocalService;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        if (task.jAM6dcNA()) {
            this.njNibPNp.zPJpxWz("remote display stopped");
        } else {
            this.njNibPNp.zPJpxWz("Unable to stop the remote display, result unsuccessful");
            android.support.v4.media.MY3jR.eszJ2B0a(this.njNibPNp.vo5p9AUA.get());
        }
        this.njNibPNp.xINpNt2d = null;
    }
}
