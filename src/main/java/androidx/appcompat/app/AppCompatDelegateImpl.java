package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.AL02fFI;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.UvR31Td;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.collection.ZQB7k;
import androidx.core.view.B7egvu;
import androidx.core.view.BcXKTU;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import androidx.core.view.ROakya;
import androidx.lifecycle.RkdvoZ;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.io.ConstantsKt;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatDelegateImpl extends androidx.appcompat.app.N1vNRFSd implements androidx.appcompat.view.menu.N1vNRFSd.MY3jR, LayoutInflater.Factory2 {
    public PopupWindow aunfN;
    public SFMiYa bBHqyf;
    public ROakya c7YX1WU9;
    public ActionBar cOkM2;
    public Rect cYUiV;
    public Window ca3iT;
    public boolean dUMDR3;
    public ViewGroup egwiL;
    public boolean fhDfH;
    public OnBackInvokedCallback fuOP47Cb;
    public OnBackInvokedDispatcher gCEutX;
    public boolean gWHlGdCk;
    public ActionBarContextView gzG2nSGx;
    public TextView hPPIn;
    public final Object i2VlO;
    public boolean iAc5tE;
    public boolean iKLSkMU1;
    public int jG3Kcwxd;
    public boolean jac3rpKK;
    public boolean jjhZYMmG;
    public O5Z56VT6 kEFka3;
    public PanelFeatureState[] kTQyJgB;
    public VI3TfJlk lMYBjm1Z;
    public androidx.appcompat.widget.AXWzg4r lw3QOa;
    public Runnable lxTJQA;
    public boolean mmRtg;
    public nozcevf.AAnYcst nhkrxQ;
    public androidx.appcompat.app.NUIvmoc pJRO5;
    public boolean pLwVUFgf;
    public boolean pl7gz;
    public Configuration qIFPdAS;
    public GU39Hcg qLTwSRg;
    public PanelFeatureState qfNLGfG;
    public int rIHX3;
    public boolean rNBr2J6;
    public int rVVCuD;
    public MenuInflater sRtu3PUY;
    public androidx.appcompat.app.O5Z56VT6 t6vEnjR;
    public View tEbMphw;
    public boolean tsE7SX;
    public boolean unpHX;
    public boolean utI2b6;
    public Rect v89owQ;
    public boolean vzUOf;
    public final Runnable w8CBmK;
    public VI3TfJlk x7Pg0Y;
    public boolean xDFeab8G;
    public int xKNXp;
    public final androidx.appcompat.app.RFQ3AA8 xnFvJEz;
    public boolean yTL1Gt;
    public CharSequence ytgMq;
    public final Context zigsCJW;
    public static final ZQB7k rpQQ1bZ = new ZQB7k();
    public static final boolean j22Ow9vN = false;
    public static final int[] e6J7pX = {R.attr.windowBackground};
    public static final boolean n9X1Hwmn = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements RNKsLmd {
        public AAnYcst() {
        }

        @Override // androidx.core.view.RNKsLmd
        public HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
            int iUTIfLNK0 = hTDmd.uTIfLNK0();
            int iE0iijGfH = AppCompatDelegateImpl.this.e0iijGfH(hTDmd, null);
            if (iUTIfLNK0 != iE0iijGfH) {
                hTDmd = hTDmd.rtsRj(hTDmd.qLLw0g(), iE0iijGfH, hTDmd.q1ORKN(), hTDmd.zPJpxWz());
            }
            return B7egvu.oqgjooY(view, hTDmd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class Bv3FS {
        public static void eszJ2B0a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                configuration3.colorMode |= configuration2.colorMode & 3;
            }
            if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                configuration3.colorMode |= configuration2.colorMode & 12;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public final class GU39Hcg implements androidx.appcompat.view.menu.HicDZW.MY3jR {
        public GU39Hcg() {
        }

        @Override // androidx.appcompat.view.menu.HicDZW.MY3jR
        public boolean aXYSYCVY(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
            Window.Callback callbackCNOKsX = AppCompatDelegateImpl.this.cNOKsX();
            if (callbackCNOKsX == null) {
                return true;
            }
            callbackCNOKsX.onMenuOpened(108, n1vNRFSd);
            return true;
        }

        @Override // androidx.appcompat.view.menu.HicDZW.MY3jR
        public void eszJ2B0a(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, boolean z10) {
            AppCompatDelegateImpl.this.oqgjooY(n1vNRFSd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class Gyx10a extends VI3TfJlk {
        public final H8UuVVi eLbhX59K;

        public Gyx10a(H8UuVVi h8UuVVi) {
            super();
            this.eLbhX59K = h8UuVVi;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.VI3TfJlk
        public IntentFilter aXYSYCVY() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.VI3TfJlk
        public int eLbhX59K() {
            return this.eLbhX59K.zDWsfFRp() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.VI3TfJlk
        public void zDWsfFRp() {
            AppCompatDelegateImpl.this.osx7Pl0E();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class HicDZW implements nozcevf.AAnYcst.MY3jR {
        public nozcevf.AAnYcst.MY3jR eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends BcXKTU {
            public MY3jR() {
            }

            @Override // androidx.core.view.CPitRVD
            public void aXYSYCVY(View view) {
                AppCompatDelegateImpl.this.gzG2nSGx.setVisibility(8);
                AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
                PopupWindow popupWindow = appCompatDelegateImpl.aunfN;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (appCompatDelegateImpl.gzG2nSGx.getParent() instanceof View) {
                    B7egvu.e13FQ6((View) AppCompatDelegateImpl.this.gzG2nSGx.getParent());
                }
                AppCompatDelegateImpl.this.gzG2nSGx.qLLw0g();
                AppCompatDelegateImpl.this.c7YX1WU9.dUI84(null);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.c7YX1WU9 = null;
                B7egvu.e13FQ6(appCompatDelegateImpl2.egwiL);
            }
        }

        public HicDZW(nozcevf.AAnYcst.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // nozcevf.AAnYcst.MY3jR
        public boolean aXYSYCVY(nozcevf.AAnYcst aAnYcst, Menu menu) {
            return this.eszJ2B0a.aXYSYCVY(aAnYcst, menu);
        }

        @Override // nozcevf.AAnYcst.MY3jR
        public boolean eLbhX59K(nozcevf.AAnYcst aAnYcst, Menu menu) {
            B7egvu.e13FQ6(AppCompatDelegateImpl.this.egwiL);
            return this.eszJ2B0a.eLbhX59K(aAnYcst, menu);
        }

        @Override // nozcevf.AAnYcst.MY3jR
        public void eszJ2B0a(nozcevf.AAnYcst aAnYcst) {
            this.eszJ2B0a.eszJ2B0a(aAnYcst);
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl.aunfN != null) {
                appCompatDelegateImpl.ca3iT.getDecorView().removeCallbacks(AppCompatDelegateImpl.this.lxTJQA);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if (appCompatDelegateImpl2.gzG2nSGx != null) {
                appCompatDelegateImpl2.qCP0O();
                AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl3.c7YX1WU9 = B7egvu.ivfTYNl(appCompatDelegateImpl3.gzG2nSGx).aXYSYCVY(0.0f);
                AppCompatDelegateImpl.this.c7YX1WU9.dUI84(new MY3jR());
            }
            AppCompatDelegateImpl appCompatDelegateImpl4 = AppCompatDelegateImpl.this;
            androidx.appcompat.app.RFQ3AA8 rfq3aa8 = appCompatDelegateImpl4.xnFvJEz;
            if (rfq3aa8 != null) {
                rfq3aa8.onSupportActionModeFinished(appCompatDelegateImpl4.nhkrxQ);
            }
            AppCompatDelegateImpl appCompatDelegateImpl5 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl5.nhkrxQ = null;
            B7egvu.e13FQ6(appCompatDelegateImpl5.egwiL);
            AppCompatDelegateImpl.this.bYzRfh();
        }

        @Override // nozcevf.AAnYcst.MY3jR
        public boolean zDWsfFRp(nozcevf.AAnYcst aAnYcst, MenuItem menuItem) {
            return this.eszJ2B0a.zDWsfFRp(aAnYcst, menuItem);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class JQAVH {
        public static String aXYSYCVY(Locale locale) {
            return locale.toLanguageTag();
        }

        public static boolean eszJ2B0a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class LNd998w implements Runnable {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends BcXKTU {
            public MY3jR() {
            }

            @Override // androidx.core.view.CPitRVD
            public void aXYSYCVY(View view) {
                AppCompatDelegateImpl.this.gzG2nSGx.setAlpha(1.0f);
                AppCompatDelegateImpl.this.c7YX1WU9.dUI84(null);
                AppCompatDelegateImpl.this.c7YX1WU9 = null;
            }

            @Override // androidx.core.view.BcXKTU, androidx.core.view.CPitRVD
            public void eLbhX59K(View view) {
                AppCompatDelegateImpl.this.gzG2nSGx.setVisibility(0);
            }
        }

        public LNd998w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            appCompatDelegateImpl.aunfN.showAtLocation(appCompatDelegateImpl.gzG2nSGx, 55, 0, 0);
            AppCompatDelegateImpl.this.qCP0O();
            if (!AppCompatDelegateImpl.this.jQ1un5PA()) {
                AppCompatDelegateImpl.this.gzG2nSGx.setAlpha(1.0f);
                AppCompatDelegateImpl.this.gzG2nSGx.setVisibility(0);
            } else {
                AppCompatDelegateImpl.this.gzG2nSGx.setAlpha(0.0f);
                AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
                appCompatDelegateImpl2.c7YX1WU9 = B7egvu.ivfTYNl(appCompatDelegateImpl2.gzG2nSGx).aXYSYCVY(1.0f);
                AppCompatDelegateImpl.this.c7YX1WU9.dUI84(new MY3jR());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Lx1jI {
        public static p4g65ppv.JQAVH aXYSYCVY(Configuration configuration) {
            return p4g65ppv.JQAVH.aXYSYCVY(configuration.getLocales().toLanguageTags());
        }

        public static void eLbhX59K(p4g65ppv.JQAVH jqavh) {
            LocaleList.setDefault(LocaleList.forLanguageTags(jqavh.dUI84()));
        }

        public static void eszJ2B0a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        public static void zDWsfFRp(Configuration configuration, p4g65ppv.JQAVH jqavh) {
            configuration.setLocales(LocaleList.forLanguageTags(jqavh.dUI84()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl.xKNXp & 1) != 0) {
                appCompatDelegateImpl.cn2fu(0);
            }
            AppCompatDelegateImpl appCompatDelegateImpl2 = AppCompatDelegateImpl.this;
            if ((appCompatDelegateImpl2.xKNXp & 4096) != 0) {
                appCompatDelegateImpl2.cn2fu(108);
            }
            AppCompatDelegateImpl appCompatDelegateImpl3 = AppCompatDelegateImpl.this;
            appCompatDelegateImpl3.fhDfH = false;
            appCompatDelegateImpl3.xKNXp = 0;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class N1vNRFSd extends BcXKTU {
        public N1vNRFSd() {
        }

        @Override // androidx.core.view.CPitRVD
        public void aXYSYCVY(View view) {
            AppCompatDelegateImpl.this.gzG2nSGx.setAlpha(1.0f);
            AppCompatDelegateImpl.this.c7YX1WU9.dUI84(null);
            AppCompatDelegateImpl.this.c7YX1WU9 = null;
        }

        @Override // androidx.core.view.BcXKTU, androidx.core.view.CPitRVD
        public void eLbhX59K(View view) {
            AppCompatDelegateImpl.this.gzG2nSGx.setVisibility(0);
            if (AppCompatDelegateImpl.this.gzG2nSGx.getParent() instanceof View) {
                B7egvu.e13FQ6((View) AppCompatDelegateImpl.this.gzG2nSGx.getParent());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class NUIvmoc extends ContentFrameLayout {
        public NUIvmoc(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImpl.this.supclA(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        public final boolean eszJ2B0a(int i10, int i11) {
            return i10 < -5 || i11 < -5 || i10 > getWidth() + 5 || i11 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !eszJ2B0a((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            AppCompatDelegateImpl.this.dhljW(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i10) {
            setBackgroundDrawable(epklhjf.MY3jR.aXYSYCVY(getContext(), i10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public final class O5Z56VT6 implements androidx.appcompat.view.menu.HicDZW.MY3jR {
        public O5Z56VT6() {
        }

        @Override // androidx.appcompat.view.menu.HicDZW.MY3jR
        public boolean aXYSYCVY(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
            Window.Callback callbackCNOKsX;
            if (n1vNRFSd != n1vNRFSd.fk0tr()) {
                return true;
            }
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (!appCompatDelegateImpl.rNBr2J6 || (callbackCNOKsX = appCompatDelegateImpl.cNOKsX()) == null || AppCompatDelegateImpl.this.utI2b6) {
                return true;
            }
            callbackCNOKsX.onMenuOpened(108, n1vNRFSd);
            return true;
        }

        @Override // androidx.appcompat.view.menu.HicDZW.MY3jR
        public void eszJ2B0a(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, boolean z10) {
            androidx.appcompat.view.menu.N1vNRFSd n1vNRFSdFk0tr = n1vNRFSd.fk0tr();
            boolean z11 = n1vNRFSdFk0tr != n1vNRFSd;
            AppCompatDelegateImpl appCompatDelegateImpl = AppCompatDelegateImpl.this;
            if (z11) {
                n1vNRFSd = n1vNRFSdFk0tr;
            }
            PanelFeatureState panelFeatureStateYRhi0ouT = appCompatDelegateImpl.yRhi0ouT(n1vNRFSd);
            if (panelFeatureStateYRhi0ouT != null) {
                if (!z11) {
                    AppCompatDelegateImpl.this.pXVfQS(panelFeatureStateYRhi0ouT, z10);
                } else {
                    AppCompatDelegateImpl.this.akPTh9t(panelFeatureStateYRhi0ouT.eszJ2B0a, panelFeatureStateYRhi0ouT, n1vNRFSdFk0tr);
                    AppCompatDelegateImpl.this.pXVfQS(panelFeatureStateYRhi0ouT, true);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class PanelFeatureState {
        public int aXYSYCVY;
        public ViewGroup dUI84;
        public int eLbhX59K;
        public int eszJ2B0a;
        public int ivfTYNl;
        public boolean jAM6dcNA;
        public boolean mTWLV;
        public View oZ7qYn;
        public int osx7Pl0E;
        public Context q1ORKN;
        public androidx.appcompat.view.menu.RFQ3AA8 qLLw0g;
        public boolean rJCQt16 = false;
        public View rjljd6i;
        public Bundle rtsRj;
        public boolean uTIfLNK0;
        public boolean uYRSwDm;
        public boolean yxejkub;
        public int zDWsfFRp;
        public androidx.appcompat.view.menu.N1vNRFSd zPJpxWz;

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes7.dex */
        public static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
            public Bundle gmzPK;
            public int njNibPNp;
            public boolean vo5p9AUA;

            /* JADX INFO: compiled from: Obfuscated */
            public class MY3jR implements Parcelable.ClassLoaderCreator {
                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.eszJ2B0a(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i10) {
                    return new SavedState[i10];
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.eszJ2B0a(parcel, null);
                }
            }

            public static SavedState eszJ2B0a(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.njNibPNp = parcel.readInt();
                boolean z10 = parcel.readInt() == 1;
                savedState.vo5p9AUA = z10;
                if (z10) {
                    savedState.gmzPK = parcel.readBundle(classLoader);
                }
                return savedState;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.njNibPNp);
                parcel.writeInt(this.vo5p9AUA ? 1 : 0);
                if (this.vo5p9AUA) {
                    parcel.writeBundle(this.gmzPK);
                }
            }
        }

        public PanelFeatureState(int i10) {
            this.eszJ2B0a = i10;
        }

        public boolean aXYSYCVY() {
            if (this.oZ7qYn == null) {
                return false;
            }
            return this.rjljd6i != null || this.qLLw0g.aXYSYCVY().getCount() > 0;
        }

        public void eLbhX59K(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
            androidx.appcompat.view.menu.RFQ3AA8 rfq3aa8;
            androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd2 = this.zPJpxWz;
            if (n1vNRFSd == n1vNRFSd2) {
                return;
            }
            if (n1vNRFSd2 != null) {
                n1vNRFSd2.m7KrVcu(this.qLLw0g);
            }
            this.zPJpxWz = n1vNRFSd;
            if (n1vNRFSd == null || (rfq3aa8 = this.qLLw0g) == null) {
                return;
            }
            n1vNRFSd.aXYSYCVY(rfq3aa8);
        }

        public androidx.appcompat.view.menu.JQAVH eszJ2B0a(androidx.appcompat.view.menu.HicDZW.MY3jR mY3jR) {
            if (this.zPJpxWz == null) {
                return null;
            }
            if (this.qLLw0g == null) {
                androidx.appcompat.view.menu.RFQ3AA8 rfq3aa8 = new androidx.appcompat.view.menu.RFQ3AA8(this.q1ORKN, phbrmr.W7Cnq5.abc_list_menu_item_layout);
                this.qLLw0g = rfq3aa8;
                rfq3aa8.rjljd6i(mY3jR);
                this.zPJpxWz.aXYSYCVY(this.qLLw0g);
            }
            return this.qLLw0g.zPJpxWz(this.dUI84);
        }

        public void zDWsfFRp(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(phbrmr.MY3jR.actionBarPopupTheme, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                themeNewTheme.applyStyle(i10, true);
            }
            themeNewTheme.resolveAttribute(phbrmr.MY3jR.panelMenuListTheme, typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                themeNewTheme.applyStyle(i11, true);
            } else {
                themeNewTheme.applyStyle(phbrmr.HicDZW.Theme_AppCompat_CompactMenu, true);
            }
            nozcevf.LNd998w lNd998w = new nozcevf.LNd998w(context, 0);
            lNd998w.getTheme().setTo(themeNewTheme);
            this.q1ORKN = lNd998w;
            TypedArray typedArrayObtainStyledAttributes = lNd998w.obtainStyledAttributes(phbrmr.JQAVH.AppCompatTheme);
            this.aXYSYCVY = typedArrayObtainStyledAttributes.getResourceId(phbrmr.JQAVH.AppCompatTheme_panelBackground, 0);
            this.osx7Pl0E = typedArrayObtainStyledAttributes.getResourceId(phbrmr.JQAVH.AppCompatTheme_android_windowAnimationStyle, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class SFMiYa extends nozcevf.HicDZW {
        public boolean gmzPK;
        public W7Cnq5 vo5p9AUA;
        public boolean xINpNt2d;
        public boolean zYD7SXW6;

        public SFMiYa(Window.Callback callback) {
            super(callback);
        }

        public boolean aXYSYCVY(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.zYD7SXW6 = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.zYD7SXW6 = false;
            }
        }

        @Override // nozcevf.HicDZW, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.zYD7SXW6) {
                return eszJ2B0a().dispatchKeyEvent(keyEvent);
            }
            return AppCompatDelegateImpl.this.supclA(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // nozcevf.HicDZW, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || AppCompatDelegateImpl.this.pfHToxF(keyEvent.getKeyCode(), keyEvent);
        }

        public void eLbhX59K(Window.Callback callback) {
            try {
                this.gmzPK = true;
                callback.onContentChanged();
            } finally {
                this.gmzPK = false;
            }
        }

        public void ivfTYNl(W7Cnq5 w7Cnq5) {
            this.vo5p9AUA = w7Cnq5;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.gmzPK) {
                eszJ2B0a().onContentChanged();
            }
        }

        @Override // nozcevf.HicDZW, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof androidx.appcompat.view.menu.N1vNRFSd)) {
                return super.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        @Override // nozcevf.HicDZW, android.view.Window.Callback
        public View onCreatePanelView(int i10) {
            View viewOnCreatePanelView;
            W7Cnq5 w7Cnq5 = this.vo5p9AUA;
            return (w7Cnq5 == null || (viewOnCreatePanelView = w7Cnq5.onCreatePanelView(i10)) == null) ? super.onCreatePanelView(i10) : viewOnCreatePanelView;
        }

        @Override // nozcevf.HicDZW, android.view.Window.Callback
        public boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            AppCompatDelegateImpl.this.bJd1xA(i10);
            return true;
        }

        @Override // nozcevf.HicDZW, android.view.Window.Callback
        public void onPanelClosed(int i10, Menu menu) {
            if (this.xINpNt2d) {
                eszJ2B0a().onPanelClosed(i10, menu);
            } else {
                super.onPanelClosed(i10, menu);
                AppCompatDelegateImpl.this.oZuW0(i10);
            }
        }

        @Override // nozcevf.HicDZW, android.view.Window.Callback
        public boolean onPreparePanel(int i10, View view, Menu menu) {
            androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd = menu instanceof androidx.appcompat.view.menu.N1vNRFSd ? (androidx.appcompat.view.menu.N1vNRFSd) menu : null;
            if (i10 == 0 && n1vNRFSd == null) {
                return false;
            }
            if (n1vNRFSd != null) {
                n1vNRFSd.baBvqf(true);
            }
            W7Cnq5 w7Cnq5 = this.vo5p9AUA;
            boolean zOnPreparePanel = w7Cnq5 != null && w7Cnq5.eszJ2B0a(i10);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i10, view, menu);
            }
            if (n1vNRFSd != null) {
                n1vNRFSd.baBvqf(false);
            }
            return zOnPreparePanel;
        }

        @Override // nozcevf.HicDZW, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i10) {
            androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd;
            PanelFeatureState panelFeatureStateK1RnCK1W = AppCompatDelegateImpl.this.k1RnCK1W(0, true);
            if (panelFeatureStateK1RnCK1W == null || (n1vNRFSd = panelFeatureStateK1RnCK1W.zPJpxWz) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, n1vNRFSd, i10);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        public final ActionMode osx7Pl0E(ActionMode.Callback callback) {
            nozcevf.XbU7b.MY3jR mY3jR = new nozcevf.XbU7b.MY3jR(AppCompatDelegateImpl.this.zigsCJW, callback);
            nozcevf.AAnYcst aAnYcstM7KrVcu = AppCompatDelegateImpl.this.m7KrVcu(mY3jR);
            if (aAnYcstM7KrVcu != null) {
                return mY3jR.ivfTYNl(aAnYcstM7KrVcu);
            }
            return null;
        }

        public void zDWsfFRp(Window.Callback callback, int i10, Menu menu) {
            try {
                this.xINpNt2d = true;
                callback.onPanelClosed(i10, menu);
            } finally {
                this.xINpNt2d = false;
            }
        }

        @Override // nozcevf.HicDZW, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            return (AppCompatDelegateImpl.this.rE2D9ww() && i10 == 0) ? osx7Pl0E(callback) : super.onWindowStartingActionMode(callback, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class U080F extends VI3TfJlk {
        public final PowerManager eLbhX59K;

        public U080F(Context context) {
            super();
            this.eLbhX59K = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.VI3TfJlk
        public IntentFilter aXYSYCVY() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.VI3TfJlk
        public int eLbhX59K() {
            return JQAVH.eszJ2B0a(this.eLbhX59K) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.VI3TfJlk
        public void zDWsfFRp() {
            AppCompatDelegateImpl.this.osx7Pl0E();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public abstract class VI3TfJlk {
        public BroadcastReceiver eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends BroadcastReceiver {
            public MY3jR() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                VI3TfJlk.this.zDWsfFRp();
            }
        }

        public VI3TfJlk() {
        }

        public abstract IntentFilter aXYSYCVY();

        public abstract int eLbhX59K();

        public void eszJ2B0a() {
            BroadcastReceiver broadcastReceiver = this.eszJ2B0a;
            if (broadcastReceiver != null) {
                try {
                    AppCompatDelegateImpl.this.zigsCJW.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.eszJ2B0a = null;
            }
        }

        public void ivfTYNl() {
            eszJ2B0a();
            IntentFilter intentFilterAXYSYCVY = aXYSYCVY();
            if (intentFilterAXYSYCVY == null || intentFilterAXYSYCVY.countActions() == 0) {
                return;
            }
            if (this.eszJ2B0a == null) {
                this.eszJ2B0a = new MY3jR();
            }
            AppCompatDelegateImpl.this.zigsCJW.registerReceiver(this.eszJ2B0a, intentFilterAXYSYCVY);
        }

        public abstract void zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class VVpVRy {
        public static OnBackInvokedCallback aXYSYCVY(Object obj, final AppCompatDelegateImpl appCompatDelegateImpl) {
            Objects.requireNonNull(appCompatDelegateImpl);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.SFMiYa
                public final void onBackInvoked() {
                    appCompatDelegateImpl.gGesuy64();
                }
            };
            androidx.appcompat.app.JQAVH.eszJ2B0a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        public static void eLbhX59K(Object obj, Object obj2) {
            androidx.appcompat.app.JQAVH.eszJ2B0a(obj).unregisterOnBackInvokedCallback(androidx.appcompat.app.HicDZW.eszJ2B0a(obj2));
        }

        public static OnBackInvokedDispatcher eszJ2B0a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface W7Cnq5 {
        boolean eszJ2B0a(int i10);

        View onCreatePanelView(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements androidx.appcompat.app.MY3jR.AAnYcst {
        public XbU7b() {
        }

        @Override // androidx.appcompat.app.MY3jR.AAnYcst
        public boolean aXYSYCVY() {
            ActionBar actionBarN84TFkA9 = AppCompatDelegateImpl.this.n84TFkA9();
            return (actionBarN84TFkA9 == null || (actionBarN84TFkA9.zPJpxWz() & 4) == 0) ? false : true;
        }

        @Override // androidx.appcompat.app.MY3jR.AAnYcst
        public Drawable eLbhX59K() {
            UvR31Td uvR31TdN84TFkA9 = UvR31Td.n84TFkA9(eszJ2B0a(), null, new int[]{phbrmr.MY3jR.homeAsUpIndicator});
            Drawable drawableDUI84 = uvR31TdN84TFkA9.dUI84(0);
            uvR31TdN84TFkA9.c1pvtY();
            return drawableDUI84;
        }

        @Override // androidx.appcompat.app.MY3jR.AAnYcst
        public Context eszJ2B0a() {
            return AppCompatDelegateImpl.this.rCZ0V();
        }

        @Override // androidx.appcompat.app.MY3jR.AAnYcst
        public void zDWsfFRp(Drawable drawable, int i10) {
            ActionBar actionBarN84TFkA9 = AppCompatDelegateImpl.this.n84TFkA9();
            if (actionBarN84TFkA9 != null) {
                actionBarN84TFkA9.jdF33N(drawable);
                actionBarN84TFkA9.nyeBEo(i10);
            }
        }
    }

    public AppCompatDelegateImpl(Activity activity, androidx.appcompat.app.RFQ3AA8 rfq3aa8) {
        this(activity, null, rfq3aa8, activity);
    }

    public static Configuration iQPti(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f10 = configuration.fontScale;
            float f11 = configuration2.fontScale;
            if (f10 != f11) {
                configuration3.fontScale = f11;
            }
            int i10 = configuration.mcc;
            int i11 = configuration2.mcc;
            if (i10 != i11) {
                configuration3.mcc = i11;
            }
            int i12 = configuration.mnc;
            int i13 = configuration2.mnc;
            if (i12 != i13) {
                configuration3.mnc = i13;
            }
            int i14 = Build.VERSION.SDK_INT;
            Lx1jI.eszJ2B0a(configuration, configuration2, configuration3);
            int i15 = configuration.touchscreen;
            int i16 = configuration2.touchscreen;
            if (i15 != i16) {
                configuration3.touchscreen = i16;
            }
            int i17 = configuration.keyboard;
            int i18 = configuration2.keyboard;
            if (i17 != i18) {
                configuration3.keyboard = i18;
            }
            int i19 = configuration.keyboardHidden;
            int i20 = configuration2.keyboardHidden;
            if (i19 != i20) {
                configuration3.keyboardHidden = i20;
            }
            int i21 = configuration.navigation;
            int i22 = configuration2.navigation;
            if (i21 != i22) {
                configuration3.navigation = i22;
            }
            int i23 = configuration.navigationHidden;
            int i24 = configuration2.navigationHidden;
            if (i23 != i24) {
                configuration3.navigationHidden = i24;
            }
            int i25 = configuration.orientation;
            int i26 = configuration2.orientation;
            if (i25 != i26) {
                configuration3.orientation = i26;
            }
            int i27 = configuration.screenLayout & 15;
            int i28 = configuration2.screenLayout;
            if (i27 != (i28 & 15)) {
                configuration3.screenLayout |= i28 & 15;
            }
            int i29 = configuration.screenLayout & 192;
            int i30 = configuration2.screenLayout;
            if (i29 != (i30 & 192)) {
                configuration3.screenLayout |= i30 & 192;
            }
            int i31 = configuration.screenLayout & 48;
            int i32 = configuration2.screenLayout;
            if (i31 != (i32 & 48)) {
                configuration3.screenLayout |= i32 & 48;
            }
            int i33 = configuration.screenLayout & 768;
            int i34 = configuration2.screenLayout;
            if (i33 != (i34 & 768)) {
                configuration3.screenLayout |= i34 & 768;
            }
            if (i14 >= 26) {
                Bv3FS.eszJ2B0a(configuration, configuration2, configuration3);
            }
            int i35 = configuration.uiMode & 15;
            int i36 = configuration2.uiMode;
            if (i35 != (i36 & 15)) {
                configuration3.uiMode |= i36 & 15;
            }
            int i37 = configuration.uiMode & 48;
            int i38 = configuration2.uiMode;
            if (i37 != (i38 & 48)) {
                configuration3.uiMode |= i38 & 48;
            }
            int i39 = configuration.screenWidthDp;
            int i40 = configuration2.screenWidthDp;
            if (i39 != i40) {
                configuration3.screenWidthDp = i40;
            }
            int i41 = configuration.screenHeightDp;
            int i42 = configuration2.screenHeightDp;
            if (i41 != i42) {
                configuration3.screenHeightDp = i42;
            }
            int i43 = configuration.smallestScreenWidthDp;
            int i44 = configuration2.smallestScreenWidthDp;
            if (i43 != i44) {
                configuration3.smallestScreenWidthDp = i44;
            }
            int i45 = configuration.densityDpi;
            int i46 = configuration2.densityDpi;
            if (i45 != i46) {
                configuration3.densityDpi = i46;
            }
        }
        return configuration3;
    }

    public final boolean aB0u11(PanelFeatureState panelFeatureState) {
        View view = panelFeatureState.rjljd6i;
        if (view != null) {
            panelFeatureState.oZ7qYn = view;
            return true;
        }
        if (panelFeatureState.zPJpxWz == null) {
            return false;
        }
        if (this.kEFka3 == null) {
            this.kEFka3 = new O5Z56VT6();
        }
        View view2 = (View) panelFeatureState.eszJ2B0a(this.kEFka3);
        panelFeatureState.oZ7qYn = view2;
        return view2 != null;
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public void aNB31q(Toolbar toolbar) {
        if (this.i2VlO instanceof Activity) {
            ActionBar actionBarN84TFkA9 = n84TFkA9();
            if (actionBarN84TFkA9 instanceof LksRT6) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.sRtu3PUY = null;
            if (actionBarN84TFkA9 != null) {
                actionBarN84TFkA9.mTWLV();
            }
            this.cOkM2 = null;
            if (toolbar != null) {
                Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(toolbar, pIeOLUO0(), this.bBHqyf);
                this.cOkM2 = jg4Z0Io9;
                this.bBHqyf.ivfTYNl(jg4Z0Io9.eLbhX59K);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.bBHqyf.ivfTYNl(null);
            }
            sMxPLer();
        }
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd.MY3jR
    public void aXYSYCVY(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
        sxIF4R1(true);
    }

    public final void ajI4U() {
        if (this.ca3iT == null) {
            Object obj = this.i2VlO;
            if (obj instanceof Activity) {
                jNLC3lHE(((Activity) obj).getWindow());
            }
        }
        if (this.ca3iT == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public void akPTh9t(int i10, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i10 >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.kTQyJgB;
                if (i10 < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i10];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.zPJpxWz;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.yxejkub) && !this.utI2b6) {
            this.bBHqyf.zDWsfFRp(this.ca3iT.getCallback(), i10, menu);
        }
    }

    public p4g65ppv.JQAVH asrpyB(Configuration configuration) {
        return Lx1jI.aXYSYCVY(configuration);
    }

    public final VI3TfJlk ax4dV(Context context) {
        if (this.x7Pg0Y == null) {
            this.x7Pg0Y = new Gyx10a(H8UuVVi.eszJ2B0a(context));
        }
        return this.x7Pg0Y;
    }

    public void bJd1xA(int i10) {
        ActionBar actionBarN84TFkA9;
        if (i10 != 108 || (actionBarN84TFkA9 = n84TFkA9()) == null) {
            return;
        }
        actionBarN84TFkA9.rjljd6i(true);
    }

    public void bYzRfh() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zPjLCAo = pjLCAo();
            if (zPjLCAo && this.fuOP47Cb == null) {
                this.fuOP47Cb = VVpVRy.aXYSYCVY(this.gCEutX, this);
            } else {
                if (zPjLCAo || (onBackInvokedCallback = this.fuOP47Cb) == null) {
                    return;
                }
                VVpVRy.eLbhX59K(this.gCEutX, onBackInvokedCallback);
                this.fuOP47Cb = null;
            }
        }
    }

    public final Configuration baBvqf(Context context, int i10, p4g65ppv.JQAVH jqavh, Configuration configuration, boolean z10) {
        int i11;
        if (i10 == 1) {
            i11 = 16;
        } else if (i10 != 2) {
            i11 = z10 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i11 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (jqavh != null) {
            elpzZmY(configuration2, jqavh);
        }
        return configuration2;
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public void bsO5Vo() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.zigsCJW);
        if (layoutInflaterFrom.getFactory() == null) {
            androidx.core.view.Jg4Z0Io9.eszJ2B0a(layoutInflaterFrom, this);
        } else {
            boolean z10 = layoutInflaterFrom.getFactory2() instanceof AppCompatDelegateImpl;
        }
    }

    public final void bzHsCEa() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.egwiL.findViewById(R.id.content);
        View decorView = this.ca3iT.getDecorView();
        contentFrameLayout.setDecorPadding(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.zigsCJW.obtainStyledAttributes(phbrmr.JQAVH.AppCompatTheme);
        typedArrayObtainStyledAttributes.getValue(phbrmr.JQAVH.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(phbrmr.JQAVH.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        int i10 = phbrmr.JQAVH.AppCompatTheme_windowFixedWidthMajor;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            typedArrayObtainStyledAttributes.getValue(i10, contentFrameLayout.getFixedWidthMajor());
        }
        int i11 = phbrmr.JQAVH.AppCompatTheme_windowFixedWidthMinor;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            typedArrayObtainStyledAttributes.getValue(i11, contentFrameLayout.getFixedWidthMinor());
        }
        int i12 = phbrmr.JQAVH.AppCompatTheme_windowFixedHeightMajor;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            typedArrayObtainStyledAttributes.getValue(i12, contentFrameLayout.getFixedHeightMajor());
        }
        int i13 = phbrmr.JQAVH.AppCompatTheme_windowFixedHeightMinor;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            typedArrayObtainStyledAttributes.getValue(i13, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    public final Window.Callback cNOKsX() {
        return this.ca3iT.getCallback();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    public final boolean cSo0B(int i10, KeyEvent keyEvent) {
        boolean zTV9jQB5;
        AudioManager audioManager;
        androidx.appcompat.widget.AXWzg4r aXWzg4r;
        if (this.nhkrxQ != null) {
            return false;
        }
        boolean zIvfTYNl = true;
        PanelFeatureState panelFeatureStateK1RnCK1W = k1RnCK1W(i10, true);
        if (i10 != 0 || (aXWzg4r = this.lw3QOa) == null || !aXWzg4r.aXYSYCVY() || ViewConfiguration.get(this.zigsCJW).hasPermanentMenuKey()) {
            boolean z10 = panelFeatureStateK1RnCK1W.yxejkub;
            if (z10 || panelFeatureStateK1RnCK1W.uYRSwDm) {
                pXVfQS(panelFeatureStateK1RnCK1W, true);
                zIvfTYNl = z10;
            } else if (panelFeatureStateK1RnCK1W.uTIfLNK0) {
                if (panelFeatureStateK1RnCK1W.jAM6dcNA) {
                    panelFeatureStateK1RnCK1W.uTIfLNK0 = false;
                    zTV9jQB5 = tV9jQB5(panelFeatureStateK1RnCK1W, keyEvent);
                } else {
                    zTV9jQB5 = true;
                }
                if (zTV9jQB5) {
                    pwNLHN6(panelFeatureStateK1RnCK1W, keyEvent);
                } else {
                    zIvfTYNl = false;
                }
            } else {
                zIvfTYNl = false;
            }
        } else if (this.lw3QOa.zDWsfFRp()) {
            zIvfTYNl = this.lw3QOa.ivfTYNl();
        } else if (this.utI2b6 || !tV9jQB5(panelFeatureStateK1RnCK1W, keyEvent)) {
            zIvfTYNl = false;
        } else {
            zIvfTYNl = this.lw3QOa.eLbhX59K();
        }
        if (zIvfTYNl && (audioManager = (AudioManager) this.zigsCJW.getApplicationContext().getSystemService("audio")) != null) {
            audioManager.playSoundEffect(0);
        }
        return zIvfTYNl;
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public boolean ceTXybVl(int i10) {
        int iHFmLjv = hFmLjv(i10);
        if (this.jjhZYMmG && iHFmLjv == 108) {
            return false;
        }
        if (this.rNBr2J6 && iHFmLjv == 1) {
            this.rNBr2J6 = false;
        }
        if (iHFmLjv == 1) {
            yeAakhkZ();
            this.jjhZYMmG = true;
            return true;
        }
        if (iHFmLjv == 2) {
            yeAakhkZ();
            this.vzUOf = true;
            return true;
        }
        if (iHFmLjv == 5) {
            yeAakhkZ();
            this.tsE7SX = true;
            return true;
        }
        if (iHFmLjv == 10) {
            yeAakhkZ();
            this.mmRtg = true;
            return true;
        }
        if (iHFmLjv == 108) {
            yeAakhkZ();
            this.rNBr2J6 = true;
            return true;
        }
        if (iHFmLjv != 109) {
            return this.ca3iT.requestFeature(iHFmLjv);
        }
        yeAakhkZ();
        this.gWHlGdCk = true;
        return true;
    }

    public void cn2fu(int i10) {
        PanelFeatureState panelFeatureStateK1RnCK1W;
        PanelFeatureState panelFeatureStateK1RnCK1W2 = k1RnCK1W(i10, true);
        if (panelFeatureStateK1RnCK1W2.zPJpxWz != null) {
            Bundle bundle = new Bundle();
            panelFeatureStateK1RnCK1W2.zPJpxWz.yiLiUsMh(bundle);
            if (bundle.size() > 0) {
                panelFeatureStateK1RnCK1W2.rtsRj = bundle;
            }
            panelFeatureStateK1RnCK1W2.zPJpxWz.gbFHS2();
            panelFeatureStateK1RnCK1W2.zPJpxWz.clear();
        }
        panelFeatureStateK1RnCK1W2.jAM6dcNA = true;
        panelFeatureStateK1RnCK1W2.rJCQt16 = true;
        if ((i10 != 108 && i10 != 0) || this.lw3QOa == null || (panelFeatureStateK1RnCK1W = k1RnCK1W(0, false)) == null) {
            return;
        }
        panelFeatureStateK1RnCK1W.uTIfLNK0 = false;
        tV9jQB5(panelFeatureStateK1RnCK1W, null);
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public void d3penA(int i10) {
        e13FQ6();
        ViewGroup viewGroup = (ViewGroup) this.egwiL.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.zigsCJW).inflate(i10, viewGroup);
        this.bBHqyf.eLbhX59K(this.ca3iT.getCallback());
    }

    public void dhljW(int i10) {
        pXVfQS(k1RnCK1W(i10, true), true);
    }

    public final int e0iijGfH(HTDmd hTDmd, Rect rect) {
        int iUTIfLNK0;
        boolean z10;
        boolean z11;
        if (hTDmd != null) {
            iUTIfLNK0 = hTDmd.uTIfLNK0();
        } else {
            iUTIfLNK0 = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.gzG2nSGx;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.gzG2nSGx.getLayoutParams();
            boolean z12 = true;
            if (this.gzG2nSGx.isShown()) {
                if (this.cYUiV == null) {
                    this.cYUiV = new Rect();
                    this.v89owQ = new Rect();
                }
                Rect rect2 = this.cYUiV;
                Rect rect3 = this.v89owQ;
                if (hTDmd == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(hTDmd.qLLw0g(), hTDmd.uTIfLNK0(), hTDmd.q1ORKN(), hTDmd.zPJpxWz());
                }
                AL02fFI.eszJ2B0a(this.egwiL, rect2, rect3);
                int i10 = rect2.top;
                int i11 = rect2.left;
                int i12 = rect2.right;
                HTDmd hTDmdZ3luKc = B7egvu.z3luKc(this.egwiL);
                int iQLLw0g = hTDmdZ3luKc == null ? 0 : hTDmdZ3luKc.qLLw0g();
                int iQ1ORKN = hTDmdZ3luKc == null ? 0 : hTDmdZ3luKc.q1ORKN();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z11 = true;
                }
                if (i10 <= 0 || this.tEbMphw != null) {
                    View view = this.tEbMphw;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i13 = marginLayoutParams2.height;
                        int i14 = marginLayoutParams.topMargin;
                        if (i13 != i14 || marginLayoutParams2.leftMargin != iQLLw0g || marginLayoutParams2.rightMargin != iQ1ORKN) {
                            marginLayoutParams2.height = i14;
                            marginLayoutParams2.leftMargin = iQLLw0g;
                            marginLayoutParams2.rightMargin = iQ1ORKN;
                            this.tEbMphw.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.zigsCJW);
                    this.tEbMphw = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iQLLw0g;
                    layoutParams.rightMargin = iQ1ORKN;
                    this.egwiL.addView(this.tEbMphw, -1, layoutParams);
                }
                View view3 = this.tEbMphw;
                z12 = view3 != null;
                if (z12 && view3.getVisibility() != 0) {
                    fJF5ikJ(this.tEbMphw);
                }
                if (!this.mmRtg && z12) {
                    iUTIfLNK0 = 0;
                }
                z10 = z12;
                z12 = z11;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                z12 = false;
            }
            if (z12) {
                this.gzG2nSGx.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.tEbMphw;
        if (view4 != null) {
            view4.setVisibility(z10 ? 0 : 8);
        }
        return iUTIfLNK0;
    }

    public final void e13FQ6() {
        if (this.jac3rpKK) {
            return;
        }
        this.egwiL = zlPyDfl();
        CharSequence charSequencePIeOLUO0 = pIeOLUO0();
        if (!TextUtils.isEmpty(charSequencePIeOLUO0)) {
            androidx.appcompat.widget.AXWzg4r aXWzg4r = this.lw3QOa;
            if (aXWzg4r != null) {
                aXWzg4r.setWindowTitle(charSequencePIeOLUO0);
            } else if (h50zL1N() != null) {
                h50zL1N().myMyVU(charSequencePIeOLUO0);
            } else {
                TextView textView = this.hPPIn;
                if (textView != null) {
                    textView.setText(charSequencePIeOLUO0);
                }
            }
        }
        bzHsCEa();
        rD35B(this.egwiL);
        this.jac3rpKK = true;
        PanelFeatureState panelFeatureStateK1RnCK1W = k1RnCK1W(0, false);
        if (this.utI2b6) {
            return;
        }
        if (panelFeatureStateK1RnCK1W == null || panelFeatureStateK1RnCK1W.zPJpxWz == null) {
            nZaGFW(108);
        }
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public void eImdmIyv(Configuration configuration) {
        ActionBar actionBarN84TFkA9;
        if (this.rNBr2J6 && this.jac3rpKK && (actionBarN84TFkA9 = n84TFkA9()) != null) {
            actionBarN84TFkA9.yxejkub(configuration);
        }
        androidx.appcompat.widget.W7Cnq5.aXYSYCVY().dUI84(this.zigsCJW);
        this.qIFPdAS = new Configuration(this.zigsCJW.getResources().getConfiguration());
        gOqrBax(false, false);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // androidx.appcompat.app.N1vNRFSd
    public void eTQUrp() {
        if (this.i2VlO instanceof Activity) {
            androidx.appcompat.app.N1vNRFSd.z3luKc(this);
        }
        if (this.fhDfH) {
            this.ca3iT.getDecorView().removeCallbacks(this.w8CBmK);
        }
        this.utI2b6 = true;
        if (this.rIHX3 != -100) {
            Object obj = this.i2VlO;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                rpQQ1bZ.put(this.i2VlO.getClass().getName(), Integer.valueOf(this.rIHX3));
            } else {
                rpQQ1bZ.remove(this.i2VlO.getClass().getName());
            }
        } else {
            rpQQ1bZ.remove(this.i2VlO.getClass().getName());
        }
        ActionBar actionBar = this.cOkM2;
        if (actionBar != null) {
            actionBar.mTWLV();
        }
        htsFy();
    }

    public void elpzZmY(Configuration configuration, p4g65ppv.JQAVH jqavh) {
        Lx1jI.zDWsfFRp(configuration, jqavh);
    }

    @Override // androidx.appcompat.view.menu.N1vNRFSd.MY3jR
    public boolean eszJ2B0a(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd, MenuItem menuItem) {
        PanelFeatureState panelFeatureStateYRhi0ouT;
        Window.Callback callbackCNOKsX = cNOKsX();
        if (callbackCNOKsX == null || this.utI2b6 || (panelFeatureStateYRhi0ouT = yRhi0ouT(n1vNRFSd.fk0tr())) == null) {
            return false;
        }
        return callbackCNOKsX.onMenuItemSelected(panelFeatureStateYRhi0ouT.eszJ2B0a, menuItem);
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public void f4bPf(View view) {
        e13FQ6();
        ViewGroup viewGroup = (ViewGroup) this.egwiL.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.bBHqyf.eLbhX59K(this.ca3iT.getCallback());
    }

    public final void fDw2PHn(int i10, p4g65ppv.JQAVH jqavh, boolean z10, Configuration configuration) {
        Resources resources = this.zigsCJW.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i10 | (resources.getConfiguration().uiMode & (-49));
        if (jqavh != null) {
            elpzZmY(configuration2, jqavh);
        }
        resources.updateConfiguration(configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            JmXmcSi.eszJ2B0a(resources);
        }
        int i11 = this.rVVCuD;
        if (i11 != 0) {
            this.zigsCJW.setTheme(i11);
            this.zigsCJW.getTheme().applyStyle(this.rVVCuD, true);
        }
        if (z10 && (this.i2VlO instanceof Activity)) {
            wzitIAJ8(configuration2);
        }
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public void fIz14cTt(int i10) {
        this.rVVCuD = i10;
    }

    public final void fJF5ikJ(View view) {
        view.setBackgroundColor((B7egvu.ydGaB1bU(view) & 8192) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(this.zigsCJW, phbrmr.RFQ3AA8.abc_decor_view_status_guard_light) : fc6oya3h.RFQ3AA8.eLbhX59K(this.zigsCJW, phbrmr.RFQ3AA8.abc_decor_view_status_guard));
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public void fk0tr() {
        ActionBar actionBarN84TFkA9 = n84TFkA9();
        if (actionBarN84TFkA9 != null) {
            actionBarN84TFkA9.egsKh(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    public final boolean g6RGH0(int i10, p4g65ppv.JQAVH jqavh, boolean z10) {
        boolean z11;
        Configuration configurationBaBvqf = baBvqf(this.zigsCJW, i10, jqavh, null, false);
        int iPGHyP = pGHyP(this.zigsCJW);
        Configuration configuration = this.qIFPdAS;
        if (configuration == null) {
            configuration = this.zigsCJW.getResources().getConfiguration();
        }
        int i11 = configuration.uiMode & 48;
        int i12 = configurationBaBvqf.uiMode & 48;
        p4g65ppv.JQAVH jqavhAsrpyB = asrpyB(configuration);
        p4g65ppv.JQAVH jqavhAsrpyB2 = jqavh == null ? null : asrpyB(configurationBaBvqf);
        int i13 = i11 != i12 ? ConstantsKt.MINIMUM_BLOCK_SIZE : 0;
        if (jqavhAsrpyB2 != null && !jqavhAsrpyB.equals(jqavhAsrpyB2)) {
            i13 |= 8196;
        }
        boolean z12 = true;
        if (((~iPGHyP) & i13) != 0 && z10 && this.pl7gz && (n9X1Hwmn || this.dUMDR3)) {
            Object obj = this.i2VlO;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z11 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i13 & 8192) != 0) {
                    ((Activity) this.i2VlO).getWindow().getDecorView().setLayoutDirection(configurationBaBvqf.getLayoutDirection());
                }
                ypmo8tp.AAnYcst.sMxPLer((Activity) this.i2VlO);
                z11 = true;
            }
        } else {
            z11 = false;
        }
        if (z11 || i13 == 0) {
            z12 = z11;
        } else {
            fDw2PHn(i12, jqavhAsrpyB2, (i13 & iPGHyP) == i13, null);
        }
        if (z12) {
            Object obj2 = this.i2VlO;
            if (obj2 instanceof AppCompatActivity) {
                if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    ((AppCompatActivity) obj2).onNightModeChanged(i10);
                }
                if ((i13 & 4) != 0) {
                    ((AppCompatActivity) this.i2VlO).onLocalesChanged(jqavh);
                }
            }
        }
        if (jqavhAsrpyB2 != null) {
            rxiMtKDl(asrpyB(this.zigsCJW.getResources().getConfiguration()));
        }
        return z12;
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public void gA0EO() {
        gOqrBax(true, false);
    }

    public boolean gGesuy64() {
        boolean z10 = this.iKLSkMU1;
        this.iKLSkMU1 = false;
        PanelFeatureState panelFeatureStateK1RnCK1W = k1RnCK1W(0, false);
        if (panelFeatureStateK1RnCK1W != null && panelFeatureStateK1RnCK1W.yxejkub) {
            if (!z10) {
                pXVfQS(panelFeatureStateK1RnCK1W, true);
            }
            return true;
        }
        nozcevf.AAnYcst aAnYcst = this.nhkrxQ;
        if (aAnYcst != null) {
            aAnYcst.eLbhX59K();
            return true;
        }
        ActionBar actionBarN84TFkA9 = n84TFkA9();
        return actionBarN84TFkA9 != null && actionBarN84TFkA9.oZ7qYn();
    }

    public final boolean gOqrBax(boolean z10, boolean z11) {
        if (this.utI2b6) {
            return false;
        }
        int iWZvYQ = wZvYQ();
        int iOG3PNj = oG3PNj(this.zigsCJW, iWZvYQ);
        p4g65ppv.JQAVH jqavhKOOHmYh = Build.VERSION.SDK_INT < 33 ? kOOHmYh(this.zigsCJW) : null;
        if (!z11 && jqavhKOOHmYh != null) {
            jqavhKOOHmYh = asrpyB(this.zigsCJW.getResources().getConfiguration());
        }
        boolean zG6RGH0 = g6RGH0(iOG3PNj, jqavhKOOHmYh, z10);
        if (iWZvYQ == 0) {
            ax4dV(this.zigsCJW).ivfTYNl();
        } else {
            VI3TfJlk vI3TfJlk = this.x7Pg0Y;
            if (vI3TfJlk != null) {
                vI3TfJlk.eszJ2B0a();
            }
        }
        if (iWZvYQ == 3) {
            zgyCN88q(this.zigsCJW).ivfTYNl();
            return zG6RGH0;
        }
        VI3TfJlk vI3TfJlk2 = this.lMYBjm1Z;
        if (vI3TfJlk2 != null) {
            vI3TfJlk2.eszJ2B0a();
        }
        return zG6RGH0;
    }

    public void gbFHS2() {
        androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd;
        androidx.appcompat.widget.AXWzg4r aXWzg4r = this.lw3QOa;
        if (aXWzg4r != null) {
            aXWzg4r.oZ7qYn();
        }
        if (this.aunfN != null) {
            this.ca3iT.getDecorView().removeCallbacks(this.lxTJQA);
            if (this.aunfN.isShowing()) {
                try {
                    this.aunfN.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.aunfN = null;
        }
        qCP0O();
        PanelFeatureState panelFeatureStateK1RnCK1W = k1RnCK1W(0, false);
        if (panelFeatureStateK1RnCK1W == null || (n1vNRFSd = panelFeatureStateK1RnCK1W.zPJpxWz) == null) {
            return;
        }
        n1vNRFSd.close();
    }

    public final ActionBar h50zL1N() {
        return this.cOkM2;
    }

    public final int hFmLjv(int i10) {
        if (i10 == 8) {
            return 108;
        }
        if (i10 == 9) {
            return 109;
        }
        return i10;
    }

    public final void htsFy() {
        VI3TfJlk vI3TfJlk = this.x7Pg0Y;
        if (vI3TfJlk != null) {
            vI3TfJlk.eszJ2B0a();
        }
        VI3TfJlk vI3TfJlk2 = this.lMYBjm1Z;
        if (vI3TfJlk2 != null) {
            vI3TfJlk2.eszJ2B0a();
        }
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public void ivfTYNl(View view, ViewGroup.LayoutParams layoutParams) {
        e13FQ6();
        ((ViewGroup) this.egwiL.findViewById(R.id.content)).addView(view, layoutParams);
        this.bBHqyf.eLbhX59K(this.ca3iT.getCallback());
    }

    public nozcevf.AAnYcst ixFdeR(nozcevf.AAnYcst.MY3jR mY3jR) {
        nozcevf.AAnYcst aAnYcstOnWindowStartingSupportActionMode;
        Context lNd998w;
        androidx.appcompat.app.RFQ3AA8 rfq3aa8;
        qCP0O();
        nozcevf.AAnYcst aAnYcst = this.nhkrxQ;
        if (aAnYcst != null) {
            aAnYcst.eLbhX59K();
        }
        if (!(mY3jR instanceof HicDZW)) {
            mY3jR = new HicDZW(mY3jR);
        }
        androidx.appcompat.app.RFQ3AA8 rfq3aa9 = this.xnFvJEz;
        if (rfq3aa9 == null || this.utI2b6) {
            aAnYcstOnWindowStartingSupportActionMode = null;
        } else {
            try {
                aAnYcstOnWindowStartingSupportActionMode = rfq3aa9.onWindowStartingSupportActionMode(mY3jR);
            } catch (AbstractMethodError unused) {
                aAnYcstOnWindowStartingSupportActionMode = null;
            }
        }
        if (aAnYcstOnWindowStartingSupportActionMode != null) {
            this.nhkrxQ = aAnYcstOnWindowStartingSupportActionMode;
        } else {
            if (this.gzG2nSGx == null) {
                if (this.iAc5tE) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.zigsCJW.getTheme();
                    theme.resolveAttribute(phbrmr.MY3jR.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.zigsCJW.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        lNd998w = new nozcevf.LNd998w(this.zigsCJW, 0);
                        lNd998w.getTheme().setTo(themeNewTheme);
                    } else {
                        lNd998w = this.zigsCJW;
                    }
                    this.gzG2nSGx = new ActionBarContextView(lNd998w);
                    PopupWindow popupWindow = new PopupWindow(lNd998w, (AttributeSet) null, phbrmr.MY3jR.actionModePopupWindowStyle);
                    this.aunfN = popupWindow;
                    androidx.core.widget.JQAVH.aXYSYCVY(popupWindow, 2);
                    this.aunfN.setContentView(this.gzG2nSGx);
                    this.aunfN.setWidth(-1);
                    lNd998w.getTheme().resolveAttribute(phbrmr.MY3jR.actionBarSize, typedValue, true);
                    this.gzG2nSGx.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, lNd998w.getResources().getDisplayMetrics()));
                    this.aunfN.setHeight(-2);
                    this.lxTJQA = new LNd998w();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.egwiL.findViewById(phbrmr.XbU7b.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(rCZ0V()));
                        this.gzG2nSGx = (ActionBarContextView) viewStubCompat.eszJ2B0a();
                    }
                }
            }
            if (this.gzG2nSGx != null) {
                qCP0O();
                this.gzG2nSGx.qLLw0g();
                nozcevf.N1vNRFSd n1vNRFSd = new nozcevf.N1vNRFSd(this.gzG2nSGx.getContext(), this.gzG2nSGx, mY3jR, this.aunfN == null);
                if (mY3jR.aXYSYCVY(n1vNRFSd, n1vNRFSd.ivfTYNl())) {
                    n1vNRFSd.qLLw0g();
                    this.gzG2nSGx.oZ7qYn(n1vNRFSd);
                    this.nhkrxQ = n1vNRFSd;
                    if (jQ1un5PA()) {
                        this.gzG2nSGx.setAlpha(0.0f);
                        ROakya rOakyaAXYSYCVY = B7egvu.ivfTYNl(this.gzG2nSGx).aXYSYCVY(1.0f);
                        this.c7YX1WU9 = rOakyaAXYSYCVY;
                        rOakyaAXYSYCVY.dUI84(new N1vNRFSd());
                    } else {
                        this.gzG2nSGx.setAlpha(1.0f);
                        this.gzG2nSGx.setVisibility(0);
                        if (this.gzG2nSGx.getParent() instanceof View) {
                            B7egvu.e13FQ6((View) this.gzG2nSGx.getParent());
                        }
                    }
                    if (this.aunfN != null) {
                        this.ca3iT.getDecorView().post(this.lxTJQA);
                    }
                } else {
                    this.nhkrxQ = null;
                }
            }
        }
        nozcevf.AAnYcst aAnYcst2 = this.nhkrxQ;
        if (aAnYcst2 != null && (rfq3aa8 = this.xnFvJEz) != null) {
            rfq3aa8.onSupportActionModeStarted(aAnYcst2);
        }
        bYzRfh();
        return this.nhkrxQ;
    }

    public final void jNLC3lHE(Window window) {
        if (this.ca3iT != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof SFMiYa) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        SFMiYa sFMiYa = new SFMiYa(callback);
        this.bBHqyf = sFMiYa;
        window.setCallback(sFMiYa);
        UvR31Td uvR31TdN84TFkA9 = UvR31Td.n84TFkA9(this.zigsCJW, null, e6J7pX);
        Drawable drawableOZ7qYn = uvR31TdN84TFkA9.oZ7qYn(0);
        if (drawableOZ7qYn != null) {
            window.setBackgroundDrawable(drawableOZ7qYn);
        }
        uvR31TdN84TFkA9.c1pvtY();
        this.ca3iT = window;
        if (Build.VERSION.SDK_INT < 33 || this.gCEutX != null) {
            return;
        }
        ydGaB1bU(null);
    }

    public final boolean jQ1un5PA() {
        ViewGroup viewGroup;
        return this.jac3rpKK && (viewGroup = this.egwiL) != null && viewGroup.isLaidOut();
    }

    public boolean jwHWK(int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            this.iKLSkMU1 = (keyEvent.getFlags() & 128) != 0;
        } else if (i10 == 82) {
            r5PETn(0, keyEvent);
            return true;
        }
        return false;
    }

    public PanelFeatureState k1RnCK1W(int i10, boolean z10) {
        PanelFeatureState[] panelFeatureStateArr = this.kTQyJgB;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i10) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i10 + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.kTQyJgB = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i10];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i10);
        panelFeatureStateArr[i10] = panelFeatureState2;
        return panelFeatureState2;
    }

    public final boolean k85yoboL(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.ca3iT.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    public p4g65ppv.JQAVH kOOHmYh(Context context) {
        p4g65ppv.JQAVH jqavhOyaOvpOs;
        if (Build.VERSION.SDK_INT >= 33 || (jqavhOyaOvpOs = androidx.appcompat.app.N1vNRFSd.oyaOvpOs()) == null) {
            return null;
        }
        p4g65ppv.JQAVH jqavhAsrpyB = asrpyB(context.getApplicationContext().getResources().getConfiguration());
        p4g65ppv.JQAVH jqavhAXYSYCVY = AXWzg4r.aXYSYCVY(jqavhOyaOvpOs, jqavhAsrpyB);
        return jqavhAXYSYCVY.ivfTYNl() ? jqavhAsrpyB : jqavhAXYSYCVY;
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public nozcevf.AAnYcst m7KrVcu(nozcevf.AAnYcst.MY3jR mY3jR) {
        androidx.appcompat.app.RFQ3AA8 rfq3aa8;
        if (mY3jR == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        nozcevf.AAnYcst aAnYcst = this.nhkrxQ;
        if (aAnYcst != null) {
            aAnYcst.eLbhX59K();
        }
        HicDZW hicDZW = new HicDZW(mY3jR);
        ActionBar actionBarN84TFkA9 = n84TFkA9();
        if (actionBarN84TFkA9 != null) {
            nozcevf.AAnYcst aAnYcstYdGaB1bU = actionBarN84TFkA9.ydGaB1bU(hicDZW);
            this.nhkrxQ = aAnYcstYdGaB1bU;
            if (aAnYcstYdGaB1bU != null && (rfq3aa8 = this.xnFvJEz) != null) {
                rfq3aa8.onSupportActionModeStarted(aAnYcstYdGaB1bU);
            }
        }
        if (this.nhkrxQ == null) {
            this.nhkrxQ = ixFdeR(hicDZW);
        }
        bYzRfh();
        return this.nhkrxQ;
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public void mK94T(Bundle bundle) {
        String strELbhX59K;
        this.pl7gz = true;
        yiLiUsMh(false);
        ajI4U();
        Object obj = this.i2VlO;
        if (obj instanceof Activity) {
            try {
                strELbhX59K = ypmo8tp.Gyx10a.eLbhX59K((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strELbhX59K = null;
            }
            if (strELbhX59K != null) {
                ActionBar actionBarH50zL1N = h50zL1N();
                if (actionBarH50zL1N == null) {
                    this.yTL1Gt = true;
                } else {
                    actionBarH50zL1N.bsO5Vo(true);
                }
            }
            androidx.appcompat.app.N1vNRFSd.zDWsfFRp(this);
        }
        this.qIFPdAS = new Configuration(this.zigsCJW.getResources().getConfiguration());
        this.dUMDR3 = true;
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public final androidx.appcompat.app.MY3jR.AAnYcst mTWLV() {
        return new XbU7b();
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public void myMyVU(View view, ViewGroup.LayoutParams layoutParams) {
        e13FQ6();
        ViewGroup viewGroup = (ViewGroup) this.egwiL.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.bBHqyf.eLbhX59K(this.ca3iT.getCallback());
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public ActionBar n84TFkA9() {
        u4hrVG5i();
        return this.cOkM2;
    }

    public final AppCompatActivity nCkWf() {
        for (Context baseContext = this.zigsCJW; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof AppCompatActivity) {
                return (AppCompatActivity) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    public final void nZaGFW(int i10) {
        this.xKNXp = (1 << i10) | this.xKNXp;
        if (this.fhDfH) {
            return;
        }
        B7egvu.oFBLnx7(this.ca3iT.getDecorView(), this.w8CBmK);
        this.fhDfH = true;
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public void nyeBEo(Bundle bundle) {
        e13FQ6();
    }

    public boolean o2Yc6s8(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 82) {
                cSo0B(0, keyEvent);
                return true;
            }
        } else if (gGesuy64()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View oFBLnx7(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z10;
        if (this.pJRO5 == null) {
            TypedArray typedArrayObtainStyledAttributes = this.zigsCJW.obtainStyledAttributes(phbrmr.JQAVH.AppCompatTheme);
            String string = typedArrayObtainStyledAttributes.getString(phbrmr.JQAVH.AppCompatTheme_viewInflaterClass);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.pJRO5 = new androidx.appcompat.app.NUIvmoc();
            } else {
                try {
                    this.pJRO5 = (androidx.appcompat.app.NUIvmoc) this.zigsCJW.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable unused) {
                    this.pJRO5 = new androidx.appcompat.app.NUIvmoc();
                }
            }
        }
        boolean z11 = j22Ow9vN;
        boolean zK85yoboL = false;
        if (z11) {
            if (this.t6vEnjR == null) {
                this.t6vEnjR = new androidx.appcompat.app.O5Z56VT6();
            }
            if (this.t6vEnjR.eszJ2B0a(attributeSet)) {
                z10 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zK85yoboL = k85yoboL((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zK85yoboL = true;
                }
                z10 = zK85yoboL;
            }
        } else {
            z10 = zK85yoboL;
        }
        return this.pJRO5.jAM6dcNA(view, str, context, attributeSet, z10, z11, true, androidx.appcompat.widget.ZQB7k.eLbhX59K());
    }

    public int oG3PNj(Context context, int i10) {
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return ax4dV(context).eLbhX59K();
            }
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3) {
                    return zgyCN88q(context).eLbhX59K();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i10;
    }

    public void oZuW0(int i10) {
        if (i10 == 108) {
            ActionBar actionBarN84TFkA9 = n84TFkA9();
            if (actionBarN84TFkA9 != null) {
                actionBarN84TFkA9.rjljd6i(false);
                return;
            }
            return;
        }
        if (i10 == 0) {
            PanelFeatureState panelFeatureStateK1RnCK1W = k1RnCK1W(i10, true);
            if (panelFeatureStateK1RnCK1W.yxejkub) {
                pXVfQS(panelFeatureStateK1RnCK1W, false);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return oFBLnx7(view, str, context, attributeSet);
    }

    public void oqgjooY(androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd) {
        if (this.xDFeab8G) {
            return;
        }
        this.xDFeab8G = true;
        this.lw3QOa.oZ7qYn();
        Window.Callback callbackCNOKsX = cNOKsX();
        if (callbackCNOKsX != null && !this.utI2b6) {
            callbackCNOKsX.onPanelClosed(108, n1vNRFSd);
        }
        this.xDFeab8G = false;
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public boolean osx7Pl0E() {
        return yiLiUsMh(true);
    }

    public final int pGHyP(Context context) {
        if (!this.pLwVUFgf && (this.i2VlO instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.i2VlO.getClass()), Build.VERSION.SDK_INT >= 29 ? 269221888 : 786432);
                if (activityInfo != null) {
                    this.jG3Kcwxd = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                this.jG3Kcwxd = 0;
            }
        }
        this.pLwVUFgf = true;
        return this.jG3Kcwxd;
    }

    public final CharSequence pIeOLUO0() {
        Object obj = this.i2VlO;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.ytgMq;
    }

    public void pXVfQS(PanelFeatureState panelFeatureState, boolean z10) {
        ViewGroup viewGroup;
        androidx.appcompat.widget.AXWzg4r aXWzg4r;
        if (z10 && panelFeatureState.eszJ2B0a == 0 && (aXWzg4r = this.lw3QOa) != null && aXWzg4r.zDWsfFRp()) {
            oqgjooY(panelFeatureState.zPJpxWz);
            return;
        }
        WindowManager windowManager = (WindowManager) this.zigsCJW.getSystemService("window");
        if (windowManager != null && panelFeatureState.yxejkub && (viewGroup = panelFeatureState.dUI84) != null) {
            windowManager.removeView(viewGroup);
            if (z10) {
                akPTh9t(panelFeatureState.eszJ2B0a, panelFeatureState, null);
            }
        }
        panelFeatureState.uTIfLNK0 = false;
        panelFeatureState.uYRSwDm = false;
        panelFeatureState.yxejkub = false;
        panelFeatureState.oZ7qYn = null;
        panelFeatureState.rJCQt16 = true;
        if (this.qfNLGfG == panelFeatureState) {
            this.qfNLGfG = null;
        }
        if (panelFeatureState.eszJ2B0a == 0) {
            bYzRfh();
        }
    }

    public boolean pfHToxF(int i10, KeyEvent keyEvent) {
        ActionBar actionBarN84TFkA9 = n84TFkA9();
        if (actionBarN84TFkA9 != null && actionBarN84TFkA9.rJCQt16(i10, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.qfNLGfG;
        if (panelFeatureState != null && xAepMXB(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.qfNLGfG;
            if (panelFeatureState2 != null) {
                panelFeatureState2.uYRSwDm = true;
            }
            return true;
        }
        if (this.qfNLGfG == null) {
            PanelFeatureState panelFeatureStateK1RnCK1W = k1RnCK1W(0, true);
            tV9jQB5(panelFeatureStateK1RnCK1W, keyEvent);
            boolean zXAepMXB = xAepMXB(panelFeatureStateK1RnCK1W, keyEvent.getKeyCode(), keyEvent, 1);
            panelFeatureStateK1RnCK1W.uTIfLNK0 = false;
            if (zXAepMXB) {
                return true;
            }
        }
        return false;
    }

    public boolean pjLCAo() {
        if (this.gCEutX == null) {
            return false;
        }
        PanelFeatureState panelFeatureStateK1RnCK1W = k1RnCK1W(0, false);
        return (panelFeatureStateK1RnCK1W != null && panelFeatureStateK1RnCK1W.yxejkub) || this.nhkrxQ != null;
    }

    public final boolean pv6OM(PanelFeatureState panelFeatureState) {
        Resources.Theme themeNewTheme;
        Context context = this.zigsCJW;
        int i10 = panelFeatureState.eszJ2B0a;
        if ((i10 == 0 || i10 == 108) && this.lw3QOa != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(phbrmr.MY3jR.actionBarTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(phbrmr.MY3jR.actionBarWidgetTheme, typedValue, true);
            } else {
                theme.resolveAttribute(phbrmr.MY3jR.actionBarWidgetTheme, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                nozcevf.LNd998w lNd998w = new nozcevf.LNd998w(context, 0);
                lNd998w.getTheme().setTo(themeNewTheme);
                context = lNd998w;
            }
        }
        androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd = new androidx.appcompat.view.menu.N1vNRFSd(context);
        n1vNRFSd.bzHsCEa(this);
        panelFeatureState.eLbhX59K(n1vNRFSd);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public final void pwNLHN6(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        int i10;
        ViewGroup.LayoutParams layoutParams;
        if (panelFeatureState.yxejkub || this.utI2b6) {
            return;
        }
        if (panelFeatureState.eszJ2B0a == 0 && (this.zigsCJW.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackCNOKsX = cNOKsX();
        if (callbackCNOKsX != null && !callbackCNOKsX.onMenuOpened(panelFeatureState.eszJ2B0a, panelFeatureState.zPJpxWz)) {
            pXVfQS(panelFeatureState, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.zigsCJW.getSystemService("window");
        if (windowManager != null && tV9jQB5(panelFeatureState, keyEvent)) {
            ViewGroup viewGroup = panelFeatureState.dUI84;
            if (viewGroup != null && !panelFeatureState.rJCQt16) {
                View view = panelFeatureState.rjljd6i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i10 = -1;
                }
                panelFeatureState.uYRSwDm = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i10, -2, panelFeatureState.zDWsfFRp, panelFeatureState.ivfTYNl, 1002, 8519680, -3);
                layoutParams2.gravity = panelFeatureState.eLbhX59K;
                layoutParams2.windowAnimations = panelFeatureState.osx7Pl0E;
                windowManager.addView(panelFeatureState.dUI84, layoutParams2);
                panelFeatureState.yxejkub = true;
                if (panelFeatureState.eszJ2B0a == 0) {
                    bYzRfh();
                }
            }
            if (viewGroup == null) {
                if (!sgCXktTD(panelFeatureState) || panelFeatureState.dUI84 == null) {
                    return;
                }
            } else if (panelFeatureState.rJCQt16 && viewGroup.getChildCount() > 0) {
                panelFeatureState.dUI84.removeAllViews();
            }
            if (!aB0u11(panelFeatureState) || !panelFeatureState.aXYSYCVY()) {
                panelFeatureState.rJCQt16 = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = panelFeatureState.oZ7qYn.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            panelFeatureState.dUI84.setBackgroundResource(panelFeatureState.aXYSYCVY);
            ViewParent parent = panelFeatureState.oZ7qYn.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(panelFeatureState.oZ7qYn);
            }
            panelFeatureState.dUI84.addView(panelFeatureState.oZ7qYn, layoutParams3);
            if (!panelFeatureState.oZ7qYn.hasFocus()) {
                panelFeatureState.oZ7qYn.requestFocus();
            }
            i10 = -2;
            panelFeatureState.uYRSwDm = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i10, -2, panelFeatureState.zDWsfFRp, panelFeatureState.ivfTYNl, 1002, 8519680, -3);
            layoutParams4.gravity = panelFeatureState.eLbhX59K;
            layoutParams4.windowAnimations = panelFeatureState.osx7Pl0E;
            windowManager.addView(panelFeatureState.dUI84, layoutParams4);
            panelFeatureState.yxejkub = true;
            if (panelFeatureState.eszJ2B0a == 0) {
                bYzRfh();
            }
        }
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public View q1ORKN(int i10) {
        e13FQ6();
        return this.ca3iT.findViewById(i10);
    }

    public void qCP0O() {
        ROakya rOakya = this.c7YX1WU9;
        if (rOakya != null) {
            rOakya.eLbhX59K();
        }
    }

    public final boolean r5PETn(int i10, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState panelFeatureStateK1RnCK1W = k1RnCK1W(i10, true);
        if (panelFeatureStateK1RnCK1W.yxejkub) {
            return false;
        }
        return tV9jQB5(panelFeatureStateK1RnCK1W, keyEvent);
    }

    public final Context rCZ0V() {
        ActionBar actionBarN84TFkA9 = n84TFkA9();
        Context contextQ1ORKN = actionBarN84TFkA9 != null ? actionBarN84TFkA9.q1ORKN() : null;
        return contextQ1ORKN == null ? this.zigsCJW : contextQ1ORKN;
    }

    public boolean rE2D9ww() {
        return this.unpHX;
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public int rJCQt16() {
        return this.rIHX3;
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public Context rjljd6i(Context context) {
        Context context2;
        this.pl7gz = true;
        int iOG3PNj = oG3PNj(context, wZvYQ());
        if (androidx.appcompat.app.N1vNRFSd.c1pvtY(context)) {
            androidx.appcompat.app.N1vNRFSd.hOK23P5(context);
        }
        p4g65ppv.JQAVH jqavhKOOHmYh = kOOHmYh(context);
        if (context instanceof ContextThemeWrapper) {
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(baBvqf(context2, iOG3PNj, jqavhKOOHmYh, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            context2 = context;
        }
        if (context2 instanceof nozcevf.LNd998w) {
            try {
                ((nozcevf.LNd998w) context2).eszJ2B0a(baBvqf(context2, iOG3PNj, jqavhKOOHmYh, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!n9X1Hwmn) {
            return super.rjljd6i(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationBaBvqf = baBvqf(context2, iOG3PNj, jqavhKOOHmYh, !configuration2.equals(configuration3) ? iQPti(configuration2, configuration3) : null, true);
        nozcevf.LNd998w lNd998w = new nozcevf.LNd998w(context2, phbrmr.HicDZW.Theme_AppCompat_Empty);
        lNd998w.eszJ2B0a(configurationBaBvqf);
        try {
            if (context2.getTheme() != null) {
                z6zhp7pd.GU39Hcg.W7Cnq5.eszJ2B0a(lNd998w.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.rjljd6i(lNd998w);
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public MenuInflater rtsRj() {
        if (this.sRtu3PUY == null) {
            u4hrVG5i();
            ActionBar actionBar = this.cOkM2;
            this.sRtu3PUY = new nozcevf.W7Cnq5(actionBar != null ? actionBar.q1ORKN() : this.zigsCJW);
        }
        return this.sRtu3PUY;
    }

    public void rxiMtKDl(p4g65ppv.JQAVH jqavh) {
        Lx1jI.eLbhX59K(jqavh);
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public void sMxPLer() {
        if (h50zL1N() == null || n84TFkA9().uYRSwDm()) {
            return;
        }
        nZaGFW(0);
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public final void sVizei(CharSequence charSequence) {
        this.ytgMq = charSequence;
        androidx.appcompat.widget.AXWzg4r aXWzg4r = this.lw3QOa;
        if (aXWzg4r != null) {
            aXWzg4r.setWindowTitle(charSequence);
            return;
        }
        if (h50zL1N() != null) {
            h50zL1N().myMyVU(charSequence);
            return;
        }
        TextView textView = this.hPPIn;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final boolean sgCXktTD(PanelFeatureState panelFeatureState) {
        panelFeatureState.zDWsfFRp(rCZ0V());
        panelFeatureState.dUI84 = new NUIvmoc(panelFeatureState.q1ORKN);
        panelFeatureState.eLbhX59K = 81;
        return true;
    }

    public boolean supclA(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.i2VlO;
        if (((obj instanceof androidx.core.view.JmXmcSi.MY3jR) || (obj instanceof androidx.appcompat.app.VI3TfJlk)) && (decorView = this.ca3iT.getDecorView()) != null && androidx.core.view.JmXmcSi.zDWsfFRp(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.bBHqyf.aXYSYCVY(this.ca3iT.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? jwHWK(keyCode, keyEvent) : o2Yc6s8(keyCode, keyEvent);
    }

    public final void sxIF4R1(boolean z10) {
        androidx.appcompat.widget.AXWzg4r aXWzg4r = this.lw3QOa;
        if (aXWzg4r == null || !aXWzg4r.aXYSYCVY() || (ViewConfiguration.get(this.zigsCJW).hasPermanentMenuKey() && !this.lw3QOa.osx7Pl0E())) {
            PanelFeatureState panelFeatureStateK1RnCK1W = k1RnCK1W(0, true);
            panelFeatureStateK1RnCK1W.rJCQt16 = true;
            pXVfQS(panelFeatureStateK1RnCK1W, false);
            pwNLHN6(panelFeatureStateK1RnCK1W, null);
            return;
        }
        Window.Callback callbackCNOKsX = cNOKsX();
        if (this.lw3QOa.zDWsfFRp() && z10) {
            this.lw3QOa.ivfTYNl();
            if (this.utI2b6) {
                return;
            }
            callbackCNOKsX.onPanelClosed(108, k1RnCK1W(0, true).zPJpxWz);
            return;
        }
        if (callbackCNOKsX == null || this.utI2b6) {
            return;
        }
        if (this.fhDfH && (this.xKNXp & 1) != 0) {
            this.ca3iT.getDecorView().removeCallbacks(this.w8CBmK);
            this.w8CBmK.run();
        }
        PanelFeatureState panelFeatureStateK1RnCK1W2 = k1RnCK1W(0, true);
        androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd = panelFeatureStateK1RnCK1W2.zPJpxWz;
        if (n1vNRFSd == null || panelFeatureStateK1RnCK1W2.jAM6dcNA || !callbackCNOKsX.onPreparePanel(0, panelFeatureStateK1RnCK1W2.rjljd6i, n1vNRFSd)) {
            return;
        }
        callbackCNOKsX.onMenuOpened(108, panelFeatureStateK1RnCK1W2.zPJpxWz);
        this.lw3QOa.eLbhX59K();
    }

    public final boolean tV9jQB5(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        androidx.appcompat.widget.AXWzg4r aXWzg4r;
        androidx.appcompat.widget.AXWzg4r aXWzg4r2;
        androidx.appcompat.widget.AXWzg4r aXWzg4r3;
        if (this.utI2b6) {
            return false;
        }
        if (panelFeatureState.uTIfLNK0) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.qfNLGfG;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            pXVfQS(panelFeatureState2, false);
        }
        Window.Callback callbackCNOKsX = cNOKsX();
        if (callbackCNOKsX != null) {
            panelFeatureState.rjljd6i = callbackCNOKsX.onCreatePanelView(panelFeatureState.eszJ2B0a);
        }
        int i10 = panelFeatureState.eszJ2B0a;
        boolean z10 = i10 == 0 || i10 == 108;
        if (z10 && (aXWzg4r3 = this.lw3QOa) != null) {
            aXWzg4r3.setMenuPrepared();
        }
        if (panelFeatureState.rjljd6i == null && (!z10 || !(h50zL1N() instanceof Jg4Z0Io9))) {
            androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd = panelFeatureState.zPJpxWz;
            if (n1vNRFSd == null || panelFeatureState.jAM6dcNA) {
                if (n1vNRFSd == null && (!pv6OM(panelFeatureState) || panelFeatureState.zPJpxWz == null)) {
                    return false;
                }
                if (z10 && this.lw3QOa != null) {
                    if (this.qLTwSRg == null) {
                        this.qLTwSRg = new GU39Hcg();
                    }
                    this.lw3QOa.setMenu(panelFeatureState.zPJpxWz, this.qLTwSRg);
                }
                panelFeatureState.zPJpxWz.gbFHS2();
                if (!callbackCNOKsX.onCreatePanelMenu(panelFeatureState.eszJ2B0a, panelFeatureState.zPJpxWz)) {
                    panelFeatureState.eLbhX59K(null);
                    if (z10 && (aXWzg4r = this.lw3QOa) != null) {
                        aXWzg4r.setMenu(null, this.qLTwSRg);
                    }
                    return false;
                }
                panelFeatureState.jAM6dcNA = false;
            }
            panelFeatureState.zPJpxWz.gbFHS2();
            Bundle bundle = panelFeatureState.rtsRj;
            if (bundle != null) {
                panelFeatureState.zPJpxWz.rrOpSI(bundle);
                panelFeatureState.rtsRj = null;
            }
            if (!callbackCNOKsX.onPreparePanel(0, panelFeatureState.rjljd6i, panelFeatureState.zPJpxWz)) {
                if (z10 && (aXWzg4r2 = this.lw3QOa) != null) {
                    aXWzg4r2.setMenu(null, this.qLTwSRg);
                }
                panelFeatureState.zPJpxWz.oFBLnx7();
                return false;
            }
            boolean z11 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.mTWLV = z11;
            panelFeatureState.zPJpxWz.setQwertyMode(z11);
            panelFeatureState.zPJpxWz.oFBLnx7();
        }
        panelFeatureState.uTIfLNK0 = true;
        panelFeatureState.uYRSwDm = false;
        this.qfNLGfG = panelFeatureState;
        return true;
    }

    public final void u4hrVG5i() {
        e13FQ6();
        if (this.rNBr2J6 && this.cOkM2 == null) {
            Object obj = this.i2VlO;
            if (obj instanceof Activity) {
                this.cOkM2 = new LksRT6((Activity) this.i2VlO, this.gWHlGdCk);
            } else if (obj instanceof Dialog) {
                this.cOkM2 = new LksRT6((Dialog) this.i2VlO);
            }
            ActionBar actionBar = this.cOkM2;
            if (actionBar != null) {
                actionBar.bsO5Vo(this.yTL1Gt);
            }
        }
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public Context uYRSwDm() {
        return this.zigsCJW;
    }

    public final int wZvYQ() {
        int i10 = this.rIHX3;
        return i10 != -100 ? i10 : androidx.appcompat.app.N1vNRFSd.yxejkub();
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public void wtGiK9b() {
        ActionBar actionBarN84TFkA9 = n84TFkA9();
        if (actionBarN84TFkA9 != null) {
            actionBarN84TFkA9.egsKh(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void wzitIAJ8(Configuration configuration) {
        Activity activity = (Activity) this.i2VlO;
        if (activity instanceof RkdvoZ) {
            if (((RkdvoZ) activity).getLifecycle().aXYSYCVY().isAtLeast(androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.dUMDR3 || this.utI2b6) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    public final boolean xAepMXB(PanelFeatureState panelFeatureState, int i10, KeyEvent keyEvent, int i11) {
        androidx.appcompat.view.menu.N1vNRFSd n1vNRFSd;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.uTIfLNK0 || tV9jQB5(panelFeatureState, keyEvent)) && (n1vNRFSd = panelFeatureState.zPJpxWz) != null) {
            zPerformShortcut = n1vNRFSd.performShortcut(i10, keyEvent, i11);
        }
        if (zPerformShortcut && (i11 & 1) == 0 && this.lw3QOa == null) {
            pXVfQS(panelFeatureState, true);
        }
        return zPerformShortcut;
    }

    public PanelFeatureState yRhi0ouT(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.kTQyJgB;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i10 = 0; i10 < length; i10++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i10];
            if (panelFeatureState != null && panelFeatureState.zPJpxWz == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // androidx.appcompat.app.N1vNRFSd
    public void ydGaB1bU(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.ydGaB1bU(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.gCEutX;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.fuOP47Cb) != null) {
            VVpVRy.eLbhX59K(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.fuOP47Cb = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.i2VlO;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.gCEutX = onBackInvokedDispatcher;
            } else {
                this.gCEutX = VVpVRy.eszJ2B0a((Activity) this.i2VlO);
            }
        } else {
            this.gCEutX = onBackInvokedDispatcher;
        }
        bYzRfh();
    }

    public final void yeAakhkZ() {
        if (this.jac3rpKK) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final boolean yiLiUsMh(boolean z10) {
        return gOqrBax(z10, true);
    }

    public final VI3TfJlk zgyCN88q(Context context) {
        if (this.lMYBjm1Z == null) {
            this.lMYBjm1Z = new U080F(context);
        }
        return this.lMYBjm1Z;
    }

    public final ViewGroup zlPyDfl() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.zigsCJW.obtainStyledAttributes(phbrmr.JQAVH.AppCompatTheme);
        int i10 = phbrmr.JQAVH.AppCompatTheme_windowActionBar;
        if (!typedArrayObtainStyledAttributes.hasValue(i10)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(phbrmr.JQAVH.AppCompatTheme_windowNoTitle, false)) {
            ceTXybVl(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(i10, false)) {
            ceTXybVl(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(phbrmr.JQAVH.AppCompatTheme_windowActionBarOverlay, false)) {
            ceTXybVl(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(phbrmr.JQAVH.AppCompatTheme_windowActionModeOverlay, false)) {
            ceTXybVl(10);
        }
        this.iAc5tE = typedArrayObtainStyledAttributes.getBoolean(phbrmr.JQAVH.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        ajI4U();
        this.ca3iT.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.zigsCJW);
        if (this.jjhZYMmG) {
            viewGroup = this.mmRtg ? (ViewGroup) layoutInflaterFrom.inflate(phbrmr.W7Cnq5.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(phbrmr.W7Cnq5.abc_screen_simple, (ViewGroup) null);
        } else if (this.iAc5tE) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(phbrmr.W7Cnq5.abc_dialog_title_material, (ViewGroup) null);
            this.gWHlGdCk = false;
            this.rNBr2J6 = false;
        } else if (this.rNBr2J6) {
            TypedValue typedValue = new TypedValue();
            this.zigsCJW.getTheme().resolveAttribute(phbrmr.MY3jR.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new nozcevf.LNd998w(this.zigsCJW, typedValue.resourceId) : this.zigsCJW).inflate(phbrmr.W7Cnq5.abc_screen_toolbar, (ViewGroup) null);
            androidx.appcompat.widget.AXWzg4r aXWzg4r = (androidx.appcompat.widget.AXWzg4r) viewGroup.findViewById(phbrmr.XbU7b.decor_content_parent);
            this.lw3QOa = aXWzg4r;
            aXWzg4r.setWindowCallback(cNOKsX());
            if (this.gWHlGdCk) {
                this.lw3QOa.dUI84(109);
            }
            if (this.vzUOf) {
                this.lw3QOa.dUI84(2);
            }
            if (this.tsE7SX) {
                this.lw3QOa.dUI84(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.rNBr2J6 + ", windowActionBarOverlay: " + this.gWHlGdCk + ", android:windowIsFloating: " + this.iAc5tE + ", windowActionModeOverlay: " + this.mmRtg + ", windowNoTitle: " + this.jjhZYMmG + " }");
        }
        B7egvu.oG3PNj(viewGroup, new AAnYcst());
        if (this.lw3QOa == null) {
            this.hPPIn = (TextView) viewGroup.findViewById(phbrmr.XbU7b.title);
        }
        AL02fFI.eLbhX59K(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(phbrmr.XbU7b.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.ca3iT.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.ca3iT.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new RFQ3AA8());
        return viewGroup;
    }

    public AppCompatDelegateImpl(Dialog dialog, androidx.appcompat.app.RFQ3AA8 rfq3aa8) {
        this(dialog.getContext(), dialog.getWindow(), rfq3aa8, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    public AppCompatDelegateImpl(Context context, Window window, androidx.appcompat.app.RFQ3AA8 rfq3aa8, Object obj) {
        AppCompatActivity appCompatActivityNCkWf;
        this.c7YX1WU9 = null;
        this.unpHX = true;
        this.rIHX3 = -100;
        this.w8CBmK = new MY3jR();
        this.zigsCJW = context;
        this.xnFvJEz = rfq3aa8;
        this.i2VlO = obj;
        if (this.rIHX3 == -100 && (obj instanceof Dialog) && (appCompatActivityNCkWf = nCkWf()) != null) {
            this.rIHX3 = appCompatActivityNCkWf.getDelegate().rJCQt16();
        }
        if (this.rIHX3 == -100) {
            ZQB7k zQB7k = rpQQ1bZ;
            Integer num = (Integer) zQB7k.get(obj.getClass().getName());
            if (num != null) {
                this.rIHX3 = num.intValue();
                zQB7k.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            jNLC3lHE(window);
        }
        androidx.appcompat.widget.W7Cnq5.oZ7qYn();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements ContentFrameLayout.MY3jR {
        public RFQ3AA8() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.MY3jR
        public void onDetachedFromWindow() {
            AppCompatDelegateImpl.this.gbFHS2();
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.MY3jR
        public void eszJ2B0a() {
        }
    }

    @Override // androidx.appcompat.app.N1vNRFSd
    public void jdF33N(Bundle bundle) {
    }

    public void rD35B(ViewGroup viewGroup) {
    }
}
