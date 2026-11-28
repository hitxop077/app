package androidx.mediarouter.app;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MediaRouteActionProvider extends androidx.core.view.AAnYcst {
    public N1vNRFSd dUI84;
    public final MY3jR ivfTYNl;
    public MediaRouteButton oZ7qYn;
    public androidx.mediarouter.media.XbU7b osx7Pl0E;
    public boolean rjljd6i;
    public final androidx.mediarouter.media.W7Cnq5 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.mediarouter.media.W7Cnq5.AAnYcst {
        public final WeakReference eszJ2B0a;

        public MY3jR(MediaRouteActionProvider mediaRouteActionProvider) {
            this.eszJ2B0a = new WeakReference(mediaRouteActionProvider);
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void aXYSYCVY(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.GU39Hcg gU39Hcg) {
            uYRSwDm(w7Cnq5);
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void dUI84(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            uYRSwDm(w7Cnq5);
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void eLbhX59K(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.GU39Hcg gU39Hcg) {
            uYRSwDm(w7Cnq5);
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void eszJ2B0a(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.GU39Hcg gU39Hcg) {
            uYRSwDm(w7Cnq5);
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void ivfTYNl(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            uYRSwDm(w7Cnq5);
        }

        public final void uYRSwDm(androidx.mediarouter.media.W7Cnq5 w7Cnq5) {
            MediaRouteActionProvider mediaRouteActionProvider = (MediaRouteActionProvider) this.eszJ2B0a.get();
            if (mediaRouteActionProvider != null) {
                mediaRouteActionProvider.yxejkub();
            } else {
                w7Cnq5.mTWLV(this);
            }
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void zDWsfFRp(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            uYRSwDm(w7Cnq5);
        }
    }

    public MediaRouteActionProvider(Context context) {
        super(context);
        this.osx7Pl0E = androidx.mediarouter.media.XbU7b.eLbhX59K;
        this.dUI84 = N1vNRFSd.eszJ2B0a();
        this.zDWsfFRp = androidx.mediarouter.media.W7Cnq5.oZ7qYn(context);
        this.ivfTYNl = new MY3jR(this);
    }

    @Override // androidx.core.view.AAnYcst
    public boolean eLbhX59K() {
        return this.rjljd6i || this.zDWsfFRp.uYRSwDm(this.osx7Pl0E, 1);
    }

    @Override // androidx.core.view.AAnYcst
    public boolean oZ7qYn() {
        return true;
    }

    @Override // androidx.core.view.AAnYcst
    public boolean osx7Pl0E() {
        MediaRouteButton mediaRouteButton = this.oZ7qYn;
        if (mediaRouteButton != null) {
            return mediaRouteButton.zDWsfFRp();
        }
        return false;
    }

    public MediaRouteButton uYRSwDm() {
        return new MediaRouteButton(eszJ2B0a());
    }

    public void yxejkub() {
        rjljd6i();
    }

    @Override // androidx.core.view.AAnYcst
    public View zDWsfFRp() {
        MediaRouteButton mediaRouteButtonUYRSwDm = uYRSwDm();
        this.oZ7qYn = mediaRouteButtonUYRSwDm;
        mediaRouteButtonUYRSwDm.setCheatSheetEnabled(true);
        this.oZ7qYn.setRouteSelector(this.osx7Pl0E);
        this.oZ7qYn.setAlwaysVisible(this.rjljd6i);
        this.oZ7qYn.setDialogFactory(this.dUI84);
        this.oZ7qYn.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
        return this.oZ7qYn;
    }
}
