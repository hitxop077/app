package gqjl703;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.cast.framework.media.ImageHints;
import com.google.android.gms.cast.framework.media.widget.CastSeekBar;
import dklu2j7.AfGFIA;
import dklu2j7.Bv3FS;
import dklu2j7.Qq2TyU2J;
import f5zilcb.VVpVRy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import n6gcj6.SFMiYa;
import n6gcj6.U080F;
import n6gcj6.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst implements uted8rvi.RFQ3AA8.MY3jR, VI3TfJlk {
    public static final mo6arccs.AAnYcst oZ7qYn = new mo6arccs.AAnYcst("UIMediaController");
    public final U080F aXYSYCVY;
    public uted8rvi.RFQ3AA8 dUI84;
    public final Activity eszJ2B0a;
    public uted8rvi.RFQ3AA8.MY3jR osx7Pl0E;
    public final Map eLbhX59K = new HashMap();
    public final Set zDWsfFRp = new HashSet();
    public RFQ3AA8 ivfTYNl = RFQ3AA8.osx7Pl0E();

    public AAnYcst(Activity activity) {
        this.eszJ2B0a = activity;
        n6gcj6.MY3jR.zDWsfFRp(activity);
        AfGFIA.eszJ2B0a(Qq2TyU2J.UI_MEDIA_CONTROLLER);
        this.aXYSYCVY = null;
    }

    private final void egsKh() {
        Iterator it2 = this.eLbhX59K.values().iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((List) it2.next()).iterator();
            while (it3.hasNext()) {
                ((MY3jR) it3.next()).aXYSYCVY();
            }
        }
    }

    private final void nyeBEo() {
        if (uYRSwDm()) {
            this.ivfTYNl.eszJ2B0a = null;
            Iterator it2 = this.eLbhX59K.values().iterator();
            while (it2.hasNext()) {
                Iterator it3 = ((List) it2.next()).iterator();
                while (it3.hasNext()) {
                    ((MY3jR) it3.next()).zDWsfFRp();
                }
            }
            VVpVRy.uTIfLNK0(this.dUI84);
            this.dUI84.oyaOvpOs(this);
            this.dUI84 = null;
        }
    }

    public void aXYSYCVY(ImageView imageView) {
        VVpVRy.osx7Pl0E("Must be called from the main thread.");
        imageView.setOnClickListener(new LNd998w(this));
        z3luKc(imageView, new dklu2j7.JQAVH(imageView, this.eszJ2B0a));
    }

    public void bsO5Vo(uted8rvi.RFQ3AA8.MY3jR mY3jR) {
        VVpVRy.osx7Pl0E("Must be called from the main thread.");
        this.osx7Pl0E = mY3jR;
    }

    public final void c1pvtY(CastSeekBar castSeekBar, int i10, boolean z10) {
        jdF33N(i10, z10);
    }

    public void dUI84(View view) {
        VVpVRy.osx7Pl0E("Must be called from the main thread.");
        z3luKc(view, new dklu2j7.GU39Hcg(view));
    }

    public final void eImdmIyv(CastSeekBar castSeekBar) {
        gA0EO();
    }

    public void eLbhX59K(ImageView imageView, Drawable drawable, Drawable drawable2, Drawable drawable3, View view, boolean z10) {
        VVpVRy.osx7Pl0E("Must be called from the main thread.");
        AfGFIA.eszJ2B0a(Qq2TyU2J.PAUSE_CONTROLLER);
        imageView.setOnClickListener(new N1vNRFSd(this));
        z3luKc(imageView, new dklu2j7.Lx1jI(imageView, this.eszJ2B0a, drawable, drawable2, drawable3, view, z10));
    }

    public final void eTQUrp(dklu2j7.U080F u080f) {
        this.zDWsfFRp.add(u080f);
    }

    public void eszJ2B0a(ImageView imageView, ImageHints imageHints, View view) {
        VVpVRy.osx7Pl0E("Must be called from the main thread.");
        z3luKc(imageView, new dklu2j7.XbU7b(imageView, this.eszJ2B0a, imageHints, 0, view));
    }

    public final void fk0tr(int i10) {
        Iterator it2 = this.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            ((dklu2j7.U080F) it2.next()).ivfTYNl(true);
        }
        uTIfLNK0();
    }

    public final void gA0EO() {
        Iterator it2 = this.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            ((dklu2j7.U080F) it2.next()).ivfTYNl(false);
        }
    }

    public void ivfTYNl(View view) {
        VVpVRy.osx7Pl0E("Must be called from the main thread.");
        view.setOnClickListener(new Lx1jI(this));
        z3luKc(view, new dklu2j7.RFQ3AA8(view, this.eszJ2B0a));
    }

    public void jAM6dcNA(ImageView imageView) {
        uTIfLNK0();
    }

    public final void jdF33N(int i10, boolean z10) {
        if (z10) {
            Iterator it2 = this.zDWsfFRp.iterator();
            while (it2.hasNext()) {
                ((dklu2j7.U080F) it2.next()).osx7Pl0E(((long) i10) + this.ivfTYNl.ivfTYNl());
            }
        }
    }

    public final void mK94T(CastSeekBar castSeekBar) {
        fk0tr(castSeekBar.getProgress());
    }

    public void mTWLV(View view, long j10) {
        uTIfLNK0();
    }

    public void n84TFkA9(View view) {
        uTIfLNK0();
    }

    public void oZ7qYn(View view, long j10) {
        VVpVRy.osx7Pl0E("Must be called from the main thread.");
        view.setOnClickListener(new HicDZW(this, j10));
        z3luKc(view, new Bv3FS(view, this.ivfTYNl));
    }

    public void osx7Pl0E(View view, long j10) {
        VVpVRy.osx7Pl0E("Must be called from the main thread.");
        view.setOnClickListener(new GU39Hcg(this, j10));
        z3luKc(view, new dklu2j7.LNd998w(view, this.ivfTYNl));
    }

    public void oyaOvpOs(View view) {
        uTIfLNK0();
    }

    public void q1ORKN() {
        VVpVRy.osx7Pl0E("Must be called from the main thread.");
        nyeBEo();
        this.eLbhX59K.clear();
        this.osx7Pl0E = null;
    }

    public void qLLw0g(View view, MY3jR mY3jR) {
        VVpVRy.osx7Pl0E("Must be called from the main thread.");
        z3luKc(view, mY3jR);
    }

    public void rJCQt16(ImageView imageView) {
        n6gcj6.MY3jR.eLbhX59K(this.eszJ2B0a.getApplicationContext()).aXYSYCVY().eLbhX59K();
    }

    public void rjljd6i(View view, int i10) {
        VVpVRy.osx7Pl0E("Must be called from the main thread.");
        view.setOnClickListener(new XbU7b(this));
        z3luKc(view, new dklu2j7.VVpVRy(view, i10));
    }

    public void rtsRj(View view, long j10) {
        uTIfLNK0();
    }

    public final RFQ3AA8 sMxPLer() {
        return this.ivfTYNl;
    }

    public uted8rvi.RFQ3AA8 uTIfLNK0() {
        VVpVRy.osx7Pl0E("Must be called from the main thread.");
        return this.dUI84;
    }

    public boolean uYRSwDm() {
        VVpVRy.osx7Pl0E("Must be called from the main thread.");
        return false;
    }

    public final void wtGiK9b(SFMiYa sFMiYa) {
        uYRSwDm();
    }

    public void yxejkub(View view) {
        uTIfLNK0();
    }

    public void zDWsfFRp(CastSeekBar castSeekBar, long j10) {
        VVpVRy.osx7Pl0E("Must be called from the main thread.");
        AfGFIA.eszJ2B0a(Qq2TyU2J.SEEK_CONTROLLER);
        castSeekBar.fdmP9GD = new JQAVH(this);
        z3luKc(castSeekBar, new dklu2j7.AAnYcst(castSeekBar, j10, this.ivfTYNl));
    }

    public void zPJpxWz(View view, int i10) {
        VVpVRy.osx7Pl0E("Must be called from the main thread.");
        view.setOnClickListener(new W7Cnq5(this));
        z3luKc(view, new dklu2j7.SFMiYa(view, i10));
    }

    public final void z3luKc(View view, MY3jR mY3jR) {
    }
}
