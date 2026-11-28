package n61oxo9k;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import com.paytm.network.utils.RedirectTrail;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.io.ConstantsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class LksRT6 {
    public static int zDWsfFRp;
    public int aXYSYCVY = -1;
    public int eLbhX59K = -1;
    public final AccessibilityNodeInfo eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class AAnYcst {
        public static void aXYSYCVY(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }

        public static CharSequence eszJ2B0a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class GU39Hcg {
        public final Object eszJ2B0a;

        public GU39Hcg(Object obj) {
            this.eszJ2B0a = obj;
        }

        public static GU39Hcg eszJ2B0a(int i10, float f10, float f11, float f12) {
            return new GU39Hcg(AccessibilityNodeInfo.RangeInfo.obtain(i10, f10, f11, f12));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class LNd998w {
        public static void aXYSYCVY(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        public static CharSequence eLbhX59K(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        public static AccessibilityNodeInfo.AccessibilityAction eszJ2B0a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        public static boolean zDWsfFRp(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class MY3jR {
        public static final MY3jR aNB31q;
        public static final MY3jR ceTXybVl;
        public static final MY3jR d3penA;
        public static final MY3jR eTQUrp;
        public static final MY3jR egsKh;
        public static final MY3jR f4bPf;
        public static final MY3jR fIz14cTt;
        public static final MY3jR fk0tr;
        public static final MY3jR gA0EO;
        public static final MY3jR gOqrBax;
        public static final MY3jR hOK23P5;
        public static final MY3jR jdF33N;
        public static final MY3jR m7KrVcu;
        public static final MY3jR myMyVU;
        public static final MY3jR nyeBEo;
        public static final MY3jR rrOpSI;
        public static final MY3jR sVizei;
        public static final MY3jR sgXstV;
        public static final MY3jR wtGiK9b;
        public static final MY3jR ydGaB1bU;
        public static final MY3jR yiLiUsMh;
        public static final MY3jR z3luKc;
        public final int aXYSYCVY;
        public final Class eLbhX59K;
        public final Object eszJ2B0a;
        public final PGzD6265 zDWsfFRp;
        public static final MY3jR ivfTYNl = new MY3jR(1, null);
        public static final MY3jR osx7Pl0E = new MY3jR(2, null);
        public static final MY3jR dUI84 = new MY3jR(4, null);
        public static final MY3jR oZ7qYn = new MY3jR(8, null);
        public static final MY3jR rjljd6i = new MY3jR(16, null);
        public static final MY3jR zPJpxWz = new MY3jR(32, null);
        public static final MY3jR qLLw0g = new MY3jR(64, null);
        public static final MY3jR q1ORKN = new MY3jR(128, null);
        public static final MY3jR uTIfLNK0 = new MY3jR(256, (CharSequence) null, PGzD6265.AAnYcst.class);
        public static final MY3jR uYRSwDm = new MY3jR(ConstantsKt.MINIMUM_BLOCK_SIZE, (CharSequence) null, PGzD6265.AAnYcst.class);
        public static final MY3jR yxejkub = new MY3jR(RedirectTrail.MAX_SERIALIZED_LEN, (CharSequence) null, PGzD6265.RFQ3AA8.class);
        public static final MY3jR mTWLV = new MY3jR(EmiUtil.EMI_PLAN_REQUEST_CODE, (CharSequence) null, PGzD6265.RFQ3AA8.class);
        public static final MY3jR rJCQt16 = new MY3jR(4096, null);
        public static final MY3jR jAM6dcNA = new MY3jR(8192, null);
        public static final MY3jR rtsRj = new MY3jR(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE, null);
        public static final MY3jR oyaOvpOs = new MY3jR(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE, null);
        public static final MY3jR n84TFkA9 = new MY3jR(65536, null);
        public static final MY3jR bsO5Vo = new MY3jR(131072, (CharSequence) null, PGzD6265.W7Cnq5.class);
        public static final MY3jR sMxPLer = new MY3jR(262144, null);
        public static final MY3jR c1pvtY = new MY3jR(524288, null);
        public static final MY3jR eImdmIyv = new MY3jR(1048576, null);
        public static final MY3jR mK94T = new MY3jR(2097152, (CharSequence) null, PGzD6265.GU39Hcg.class);

        static {
            int i10 = Build.VERSION.SDK_INT;
            eTQUrp = new MY3jR(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            nyeBEo = new MY3jR(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, PGzD6265.N1vNRFSd.class);
            wtGiK9b = new MY3jR(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            jdF33N = new MY3jR(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            gA0EO = new MY3jR(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            fk0tr = new MY3jR(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            z3luKc = new MY3jR(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            egsKh = new MY3jR(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            ceTXybVl = new MY3jR(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            d3penA = new MY3jR(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            f4bPf = new MY3jR(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            myMyVU = new MY3jR(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, PGzD6265.XbU7b.class);
            sgXstV = new MY3jR(i10 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, PGzD6265.LNd998w.class);
            ydGaB1bU = new MY3jR(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            aNB31q = new MY3jR(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            fIz14cTt = new MY3jR(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            sVizei = new MY3jR(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            m7KrVcu = new MY3jR(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            rrOpSI = new MY3jR(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            hOK23P5 = new MY3jR(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            yiLiUsMh = new MY3jR(i10 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            gOqrBax = new MY3jR(i10 >= 34 ? LNd998w.eszJ2B0a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public MY3jR(int i10, CharSequence charSequence) {
            this(null, i10, charSequence, null, null);
        }

        public int aXYSYCVY() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.eszJ2B0a).getId();
        }

        public CharSequence eLbhX59K() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.eszJ2B0a).getLabel();
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            Object obj2 = this.eszJ2B0a;
            if (obj2 == null) {
                return mY3jR.eszJ2B0a == null;
            }
            return obj2.equals(mY3jR.eszJ2B0a);
        }

        public MY3jR eszJ2B0a(CharSequence charSequence, PGzD6265 pGzD6265) {
            return new MY3jR(null, this.aXYSYCVY, charSequence, pGzD6265, this.eLbhX59K);
        }

        public int hashCode() {
            Object obj = this.eszJ2B0a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AccessibilityActionCompat: ");
            String strZPJpxWz = LksRT6.zPJpxWz(this.aXYSYCVY);
            if (strZPJpxWz.equals("ACTION_UNKNOWN") && eLbhX59K() != null) {
                strZPJpxWz = eLbhX59K().toString();
            }
            sb2.append(strZPJpxWz);
            return sb2.toString();
        }

        public boolean zDWsfFRp(View view, Bundle bundle) {
            if (this.zDWsfFRp == null) {
                return false;
            }
            Class cls = this.eLbhX59K;
            if (cls != null) {
                try {
                    android.support.v4.media.MY3jR.eszJ2B0a(cls.getDeclaredConstructor(null).newInstance(null));
                    throw null;
                } catch (Exception unused) {
                    Class cls2 = this.eLbhX59K;
                    if (cls2 != null) {
                        cls2.getName();
                    }
                }
            }
            return this.zDWsfFRp.eszJ2B0a(view, null);
        }

        public MY3jR(int i10, CharSequence charSequence, PGzD6265 pGzD6265) {
            this(null, i10, charSequence, pGzD6265, null);
        }

        public MY3jR(Object obj) {
            this(obj, 0, null, null, null);
        }

        public MY3jR(int i10, CharSequence charSequence, Class cls) {
            this(null, i10, charSequence, null, cls);
        }

        public MY3jR(Object obj, int i10, CharSequence charSequence, PGzD6265 pGzD6265, Class cls) {
            this.aXYSYCVY = i10;
            this.zDWsfFRp = pGzD6265;
            if (obj == null) {
                this.eszJ2B0a = new AccessibilityNodeInfo.AccessibilityAction(i10, charSequence);
            } else {
                this.eszJ2B0a = obj;
            }
            this.eLbhX59K = cls;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class N1vNRFSd {
        public static int aXYSYCVY(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getChecked();
        }

        public static int eLbhX59K(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getExpandedState();
        }

        public static boolean ivfTYNl(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isFieldRequired();
        }

        public static CharSequence zDWsfFRp(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getSupplementalDescription();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 {
        public static boolean aXYSYCVY(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }

        public static String eszJ2B0a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class W7Cnq5 {
        public final Object eszJ2B0a;

        public W7Cnq5(Object obj) {
            this.eszJ2B0a = obj;
        }

        public static W7Cnq5 osx7Pl0E(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
            return new W7Cnq5(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10, z11));
        }

        public int aXYSYCVY() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.eszJ2B0a).getColumnSpan();
        }

        public int eLbhX59K() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.eszJ2B0a).getRowIndex();
        }

        public int eszJ2B0a() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.eszJ2B0a).getColumnIndex();
        }

        public boolean ivfTYNl() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.eszJ2B0a).isHeading();
        }

        public int zDWsfFRp() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.eszJ2B0a).getRowSpan();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class XbU7b {
        public final Object eszJ2B0a;

        public XbU7b(Object obj) {
            this.eszJ2B0a = obj;
        }

        public static XbU7b eLbhX59K(int i10, int i11, boolean z10) {
            return new XbU7b(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10));
        }

        public static XbU7b zDWsfFRp(int i10, int i11, boolean z10, int i12) {
            return new XbU7b(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10, i12));
        }

        public boolean aXYSYCVY() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.eszJ2B0a).isHierarchical();
        }

        public int eszJ2B0a() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.eszJ2B0a).getSelectionMode();
        }
    }

    public LksRT6(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.eszJ2B0a = accessibilityNodeInfo;
    }

    public static LksRT6 cn2fu(LksRT6 lksRT6) {
        return iqeJCB(AccessibilityNodeInfo.obtain(lksRT6.eszJ2B0a));
    }

    public static String eTQUrp(int i10) {
        if (i10 == 0) {
            return "UNDEFINED";
        }
        if (i10 == 1) {
            return "COLLAPSED";
        }
        if (i10 != 2) {
            return i10 != 3 ? "UNKNOWN" : "FULL";
        }
        return "PARTIAL";
    }

    public static LksRT6 gbFHS2() {
        return iqeJCB(AccessibilityNodeInfo.obtain());
    }

    public static LksRT6 iqeJCB(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new LksRT6(accessibilityNodeInfo);
    }

    public static ClickableSpan[] oyaOvpOs(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    public static LksRT6 supclA(View view) {
        return iqeJCB(AccessibilityNodeInfo.obtain(view));
    }

    public static String zPJpxWz(int i10) {
        if (i10 == 1) {
            return "ACTION_FOCUS";
        }
        if (i10 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i10) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case ConstantsKt.MINIMUM_BLOCK_SIZE /* 512 */:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case RedirectTrail.MAX_SERIALIZED_LEN /* 1024 */:
                return "ACTION_NEXT_HTML_ELEMENT";
            case EmiUtil.EMI_PLAN_REQUEST_CODE /* 2048 */:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE /* 16384 */:
                return "ACTION_COPY";
            case p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE /* 32768 */:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i10) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i10) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i10) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    public void aB0u11(Object obj) {
        this.eszJ2B0a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((XbU7b) obj).eszJ2B0a);
    }

    public final int aNB31q(ClickableSpan clickableSpan, SparseArray sparseArray) {
        if (sparseArray != null) {
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray.valueAt(i10)).get())) {
                    return sparseArray.keyAt(i10);
                }
            }
        }
        int i11 = zDWsfFRp;
        zDWsfFRp = i11 + 1;
        return i11;
    }

    public void aXYSYCVY(MY3jR mY3jR) {
        this.eszJ2B0a.addAction((AccessibilityNodeInfo.AccessibilityAction) mY3jR.eszJ2B0a);
    }

    public boolean ajI4U(MY3jR mY3jR) {
        return this.eszJ2B0a.removeAction((AccessibilityNodeInfo.AccessibilityAction) mY3jR.eszJ2B0a);
    }

    public boolean akPTh9t() {
        return this.eszJ2B0a.isImportantForAccessibility();
    }

    public void asrpyB(boolean z10) {
        this.eszJ2B0a.setCanOpenPopup(z10);
    }

    public void ax4dV(Rect rect) {
        this.eszJ2B0a.setBoundsInScreen(rect);
    }

    public void bJd1xA(boolean z10) {
        this.eszJ2B0a.setImportantForAccessibility(z10);
    }

    public void bYzRfh(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            AAnYcst.aXYSYCVY(this.eszJ2B0a, charSequence);
        } else {
            this.eszJ2B0a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public boolean baBvqf() {
        return Build.VERSION.SDK_INT >= 26 ? this.eszJ2B0a.isShowingHintText() : q1ORKN(4);
    }

    public W7Cnq5 bsO5Vo() {
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = this.eszJ2B0a.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            return new W7Cnq5(collectionItemInfo);
        }
        return null;
    }

    public boolean bzHsCEa() {
        return Build.VERSION.SDK_INT >= 36 ? N1vNRFSd.ivfTYNl(this.eszJ2B0a) : this.eszJ2B0a.getExtras().getBoolean("androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY");
    }

    public CharSequence c1pvtY() {
        return this.eszJ2B0a.getContentDescription();
    }

    public void cNOKsX(CharSequence charSequence) {
        this.eszJ2B0a.setClassName(charSequence);
    }

    public void cSo0B(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.eszJ2B0a.setHintText(charSequence);
        } else {
            this.eszJ2B0a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    public CharSequence ceTXybVl() {
        return Build.VERSION.SDK_INT >= 36 ? N1vNRFSd.zDWsfFRp(this.eszJ2B0a) : this.eszJ2B0a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.SUPPLEMENTAL_DESCRIPTION_KEY");
    }

    public final void dUI84() {
        this.eszJ2B0a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.eszJ2B0a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.eszJ2B0a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.eszJ2B0a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    public boolean dhljW() {
        return this.eszJ2B0a.isScrollable();
    }

    public void e0iijGfH(int i10, int i11) {
        this.eszJ2B0a.setTextSelection(i10, i11);
    }

    public CharSequence eImdmIyv() {
        return this.eszJ2B0a.getError();
    }

    public void eLbhX59K(View view) {
        this.eszJ2B0a.addChild(view);
    }

    public CharSequence egsKh() {
        return Build.VERSION.SDK_INT >= 30 ? AAnYcst.eszJ2B0a(this.eszJ2B0a) : this.eszJ2B0a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public void elpzZmY(View view, int i10) {
        this.aXYSYCVY = i10;
        this.eszJ2B0a.setParent(view, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof LksRT6)) {
            return false;
        }
        LksRT6 lksRT6 = (LksRT6) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.eszJ2B0a;
        if (accessibilityNodeInfo == null) {
            if (lksRT6.eszJ2B0a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(lksRT6.eszJ2B0a)) {
            return false;
        }
        return this.eLbhX59K == lksRT6.eLbhX59K && this.aXYSYCVY == lksRT6.aXYSYCVY;
    }

    public void eszJ2B0a(int i10) {
        this.eszJ2B0a.addAction(i10);
    }

    public CharSequence f4bPf() {
        return Build.VERSION.SDK_INT >= 28 ? this.eszJ2B0a.getTooltipText() : this.eszJ2B0a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
    }

    public void fDw2PHn(CharSequence charSequence) {
        this.eszJ2B0a.setText(charSequence);
    }

    public boolean fIz14cTt() {
        return Build.VERSION.SDK_INT >= 34 ? LNd998w.zDWsfFRp(this.eszJ2B0a) : q1ORKN(64);
    }

    public void fJF5ikJ(View view) {
        this.eszJ2B0a.setTraversalAfter(view);
    }

    public CharSequence fk0tr() {
        return this.eszJ2B0a.getPackageName();
    }

    public void g6RGH0(View view, int i10) {
        this.eLbhX59K = i10;
        this.eszJ2B0a.setSource(view, i10);
    }

    public final SparseArray gA0EO(View view) {
        SparseArray sparseArrayZ3luKc = z3luKc(view);
        if (sparseArrayZ3luKc != null) {
            return sparseArrayZ3luKc;
        }
        SparseArray sparseArray = new SparseArray();
        view.setTag(qojn7z.RFQ3AA8.tag_accessibility_clickable_spans, sparseArray);
        return sparseArray;
    }

    public void gGesuy64(boolean z10) {
        this.eszJ2B0a.setEnabled(z10);
    }

    public boolean gOqrBax() {
        return this.eszJ2B0a.isEnabled();
    }

    public void h50zL1N(int i10) {
        this.eszJ2B0a.setMaxTextLength(i10);
    }

    public void hFmLjv(View view) {
        this.aXYSYCVY = -1;
        this.eszJ2B0a.setParent(view);
    }

    public boolean hOK23P5() {
        return this.eszJ2B0a.isClickable();
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.eszJ2B0a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public boolean htsFy() {
        return this.eszJ2B0a.isPassword();
    }

    public void iQJlO(boolean z10) {
        this.eszJ2B0a.setVisibleToUser(z10);
    }

    public void iQPti(boolean z10) {
        this.eszJ2B0a.setAccessibilityFocused(z10);
    }

    public final void ivfTYNl(ClickableSpan clickableSpan, Spanned spanned, int i10) {
        oZ7qYn("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        oZ7qYn("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        oZ7qYn("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        oZ7qYn("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i10));
    }

    public void ixFdeR(boolean z10) {
        this.eszJ2B0a.setScrollable(z10);
    }

    public int jAM6dcNA() {
        return this.eszJ2B0a.getChildCount();
    }

    public boolean jNLC3lHE() {
        return this.eszJ2B0a.isFocusable();
    }

    public void jQ1un5PA(GU39Hcg gU39Hcg) {
        this.eszJ2B0a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) gU39Hcg.eszJ2B0a);
    }

    public int jdF33N() {
        return this.eszJ2B0a.getMovementGranularities();
    }

    public void jwHWK(CharSequence charSequence) {
        this.eszJ2B0a.setError(charSequence);
    }

    public void k1RnCK1W(boolean z10) {
        this.eszJ2B0a.setCheckable(z10);
    }

    public void k3b39g5(View view, int i10) {
        this.eszJ2B0a.setTraversalBefore(view, i10);
    }

    public void k85yoboL(CharSequence charSequence) {
        this.eszJ2B0a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public boolean kOOHmYh() {
        return this.eszJ2B0a.isFocused();
    }

    public void kuaYnerb(View view) {
        this.eszJ2B0a.setTraversalBefore(view);
    }

    public boolean m7KrVcu() {
        return this.eszJ2B0a.isCheckable();
    }

    public int mK94T() {
        return Build.VERSION.SDK_INT >= 36 ? N1vNRFSd.eLbhX59K(this.eszJ2B0a) : this.eszJ2B0a.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.EXPANDED_STATE_KEY", 0);
    }

    public int mTWLV() {
        return Build.VERSION.SDK_INT >= 36 ? N1vNRFSd.aXYSYCVY(this.eszJ2B0a) : this.eszJ2B0a.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.CHECKED_KEY", this.eszJ2B0a.isChecked() ? 1 : 0);
    }

    public String myMyVU() {
        return Build.VERSION.SDK_INT >= 33 ? RFQ3AA8.eszJ2B0a(this.eszJ2B0a) : this.eszJ2B0a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public XbU7b n84TFkA9() {
        AccessibilityNodeInfo.CollectionInfo collectionInfo = this.eszJ2B0a.getCollectionInfo();
        if (collectionInfo != null) {
            return new XbU7b(collectionInfo);
        }
        return null;
    }

    public void nCkWf(boolean z10) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.eszJ2B0a.setShowingHintText(z10);
        } else {
            pGHyP(4, z10);
        }
    }

    public void nZaGFW(boolean z10) {
        this.eszJ2B0a.setContentInvalid(z10);
    }

    public Bundle nyeBEo() {
        return this.eszJ2B0a.getExtras();
    }

    public void o2Yc6s8(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.eszJ2B0a.setHeading(z10);
        } else {
            pGHyP(2, z10);
        }
    }

    public boolean oFBLnx7() {
        return this.eszJ2B0a.isVisibleToUser();
    }

    public void oG3PNj(boolean z10) {
        this.eszJ2B0a.setEditable(z10);
    }

    public final List oZ7qYn(String str) {
        ArrayList<Integer> integerArrayList = this.eszJ2B0a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.eszJ2B0a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    public void oZuW0(View view) {
        this.eszJ2B0a.setLabelFor(view);
    }

    public boolean oqgjooY() {
        return this.eszJ2B0a.isLongClickable();
    }

    public void osx7Pl0E(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            dUI84();
            yRhi0ouT(view);
            ClickableSpan[] clickableSpanArrOyaOvpOs = oyaOvpOs(charSequence);
            if (clickableSpanArrOyaOvpOs == null || clickableSpanArrOyaOvpOs.length <= 0) {
                return;
            }
            nyeBEo().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", qojn7z.RFQ3AA8.accessibility_action_clickable_span);
            SparseArray sparseArrayGA0EO = gA0EO(view);
            for (int i10 = 0; i10 < clickableSpanArrOyaOvpOs.length; i10++) {
                int iANB31q = aNB31q(clickableSpanArrOyaOvpOs[i10], sparseArrayGA0EO);
                sparseArrayGA0EO.put(iANB31q, new WeakReference(clickableSpanArrOyaOvpOs[i10]));
                ivfTYNl(clickableSpanArrOyaOvpOs[i10], (Spanned) charSequence, iANB31q);
            }
        }
    }

    public final void pGHyP(int i10, boolean z10) {
        Bundle bundleNyeBEo = nyeBEo();
        if (bundleNyeBEo != null) {
            int i11 = bundleNyeBEo.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i10);
            if (!z10) {
                i10 = 0;
            }
            bundleNyeBEo.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i10 | i11);
        }
    }

    public void pIeOLUO0(boolean z10) {
        this.eszJ2B0a.setChecked(z10);
    }

    public boolean pXVfQS() {
        return this.eszJ2B0a.isSelected();
    }

    public AccessibilityNodeInfo pe41HzYS() {
        return this.eszJ2B0a;
    }

    public void pfHToxF(boolean z10) {
        this.eszJ2B0a.setFocused(z10);
    }

    public void pjLCAo(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.eszJ2B0a.setScreenReaderFocusable(z10);
        } else {
            pGHyP(1, z10);
        }
    }

    public void pv6OM(CharSequence charSequence) {
        this.eszJ2B0a.setContentDescription(charSequence);
    }

    public void pwNLHN6(boolean z10) {
        this.eszJ2B0a.setLongClickable(z10);
    }

    public final boolean q1ORKN(int i10) {
        Bundle bundleNyeBEo = nyeBEo();
        return bundleNyeBEo != null && (bundleNyeBEo.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i10) == i10;
    }

    public boolean qCP0O(int i10, Bundle bundle) {
        return this.eszJ2B0a.performAction(i10, bundle);
    }

    public int qLLw0g() {
        return this.eszJ2B0a.getActions();
    }

    public void r1Qlf(String str) {
        this.eszJ2B0a.setViewIdResourceName(str);
    }

    public void r5PETn(boolean z10) {
        this.eszJ2B0a.setFocusable(z10);
    }

    public void rCZ0V(List list) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.eszJ2B0a.setAvailableExtraData(list);
        }
    }

    public void rD35B(int i10) {
        this.eszJ2B0a.setLiveRegion(i10);
    }

    public void rE2D9ww(boolean z10) {
        this.eszJ2B0a.setDismissable(z10);
    }

    public final String rJCQt16() {
        int iMTWLV = mTWLV();
        if (iMTWLV == 1) {
            return "TRUE";
        }
        return iMTWLV == 2 ? "PARTIAL" : "FALSE";
    }

    public List rjljd6i() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.eszJ2B0a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new MY3jR(actionList.get(i10)));
        }
        return arrayList;
    }

    public boolean rrOpSI() {
        return this.eszJ2B0a.isChecked();
    }

    public CharSequence rtsRj() {
        return this.eszJ2B0a.getClassName();
    }

    public void rxiMtKDl(boolean z10) {
        this.eszJ2B0a.setPassword(z10);
    }

    public CharSequence sMxPLer() {
        return Build.VERSION.SDK_INT >= 34 ? LNd998w.eLbhX59K(this.eszJ2B0a) : this.eszJ2B0a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public boolean sVizei() {
        return this.eszJ2B0a.isAccessibilityFocused();
    }

    public void sgCXktTD(Object obj) {
        this.eszJ2B0a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((W7Cnq5) obj).eszJ2B0a);
    }

    public String sgXstV() {
        return this.eszJ2B0a.getViewIdResourceName();
    }

    public void sxIF4R1(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.eszJ2B0a.setPaneTitle(charSequence);
        } else {
            this.eszJ2B0a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public void tV9jQB5(CharSequence charSequence) {
        this.eszJ2B0a.setPackageName(charSequence);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        Rect rect = new Rect();
        uTIfLNK0(rect);
        sb2.append("; boundsInParent: " + rect);
        uYRSwDm(rect);
        sb2.append("; boundsInScreen: " + rect);
        yxejkub(rect);
        sb2.append("; boundsInWindow: " + rect);
        sb2.append("; packageName: ");
        sb2.append(fk0tr());
        sb2.append("; className: ");
        sb2.append(rtsRj());
        sb2.append("; text: ");
        sb2.append(d3penA());
        sb2.append("; error: ");
        sb2.append(eImdmIyv());
        sb2.append("; maxTextLength: ");
        sb2.append(wtGiK9b());
        sb2.append("; stateDescription: ");
        sb2.append(egsKh());
        sb2.append("; contentDescription: ");
        sb2.append(c1pvtY());
        sb2.append("; supplementalDescription: ");
        sb2.append(ceTXybVl());
        sb2.append("; tooltipText: ");
        sb2.append(f4bPf());
        sb2.append("; viewIdResName: ");
        sb2.append(sgXstV());
        sb2.append("; uniqueId: ");
        sb2.append(myMyVU());
        sb2.append("; checkable: ");
        sb2.append(m7KrVcu());
        sb2.append("; checked: ");
        sb2.append(rJCQt16());
        sb2.append("; fieldRequired: ");
        sb2.append(bzHsCEa());
        sb2.append("; focusable: ");
        sb2.append(jNLC3lHE());
        sb2.append("; focused: ");
        sb2.append(kOOHmYh());
        sb2.append("; selected: ");
        sb2.append(pXVfQS());
        sb2.append("; clickable: ");
        sb2.append(hOK23P5());
        sb2.append("; longClickable: ");
        sb2.append(oqgjooY());
        sb2.append("; contextClickable: ");
        sb2.append(yiLiUsMh());
        sb2.append("; expandedState: ");
        sb2.append(eTQUrp(mK94T()));
        sb2.append("; enabled: ");
        sb2.append(gOqrBax());
        sb2.append("; password: ");
        sb2.append(htsFy());
        sb2.append("; scrollable: " + dhljW());
        sb2.append("; containerTitle: ");
        sb2.append(sMxPLer());
        sb2.append("; granularScrollingSupported: ");
        sb2.append(wZvYQ());
        sb2.append("; importantForAccessibility: ");
        sb2.append(akPTh9t());
        sb2.append("; visible: ");
        sb2.append(oFBLnx7());
        sb2.append("; isTextSelectable: ");
        sb2.append(zlPyDfl());
        sb2.append("; accessibilityDataSensitive: ");
        sb2.append(fIz14cTt());
        sb2.append("; [");
        List listRjljd6i = rjljd6i();
        for (int i10 = 0; i10 < listRjljd6i.size(); i10++) {
            MY3jR mY3jR = (MY3jR) listRjljd6i.get(i10);
            String strZPJpxWz = zPJpxWz(mY3jR.aXYSYCVY());
            if (strZPJpxWz.equals("ACTION_UNKNOWN") && mY3jR.eLbhX59K() != null) {
                strZPJpxWz = mY3jR.eLbhX59K().toString();
            }
            sb2.append(strZPJpxWz);
            if (i10 != listRjljd6i.size() - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public void u4hrVG5i(boolean z10) {
        this.eszJ2B0a.setClickable(z10);
    }

    public void uTIfLNK0(Rect rect) {
        this.eszJ2B0a.getBoundsInParent(rect);
    }

    public void uYRSwDm(Rect rect) {
        this.eszJ2B0a.getBoundsInScreen(rect);
    }

    public boolean wZvYQ() {
        return q1ORKN(67108864);
    }

    public int wtGiK9b() {
        return this.eszJ2B0a.getMaxTextLength();
    }

    public void wzitIAJ8(View view) {
        this.eLbhX59K = -1;
        this.eszJ2B0a.setSource(view);
    }

    public void xAepMXB(int i10) {
        this.eszJ2B0a.setMovementGranularities(i10);
    }

    public void xtDvlagA(View view, int i10) {
        this.eszJ2B0a.setTraversalAfter(view, i10);
    }

    public final void yRhi0ouT(View view) {
        SparseArray sparseArrayZ3luKc = z3luKc(view);
        if (sparseArrayZ3luKc != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < sparseArrayZ3luKc.size(); i10++) {
                if (((WeakReference) sparseArrayZ3luKc.valueAt(i10)).get() == null) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                sparseArrayZ3luKc.remove(((Integer) arrayList.get(i11)).intValue());
            }
        }
    }

    public final boolean ydGaB1bU() {
        return !oZ7qYn("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    public void yeAakhkZ(boolean z10) {
        this.eszJ2B0a.setSelected(z10);
    }

    public boolean yiLiUsMh() {
        return this.eszJ2B0a.isContextClickable();
    }

    public void yxejkub(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            LNd998w.aXYSYCVY(this.eszJ2B0a, rect);
            return;
        }
        Rect rect2 = (Rect) this.eszJ2B0a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public final SparseArray z3luKc(View view) {
        return (SparseArray) view.getTag(qojn7z.RFQ3AA8.tag_accessibility_clickable_spans);
    }

    public void zDWsfFRp(View view, int i10) {
        this.eszJ2B0a.addChild(view, i10);
    }

    public void zgyCN88q(Rect rect) {
        this.eszJ2B0a.setBoundsInParent(rect);
    }

    public boolean zlPyDfl() {
        return Build.VERSION.SDK_INT >= 33 ? RFQ3AA8.aXYSYCVY(this.eszJ2B0a) : q1ORKN(8388608);
    }

    public CharSequence d3penA() {
        if (ydGaB1bU()) {
            List listOZ7qYn = oZ7qYn(YXAkFhvmrjl.hDUCpywsVWLko);
            List listOZ7qYn2 = oZ7qYn("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            List listOZ7qYn3 = oZ7qYn("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            List listOZ7qYn4 = oZ7qYn("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
            SpannableString spannableString = new SpannableString(TextUtils.substring(this.eszJ2B0a.getText(), 0, this.eszJ2B0a.getText().length()));
            for (int i10 = 0; i10 < listOZ7qYn.size(); i10++) {
                spannableString.setSpan(new n61oxo9k.MY3jR(((Integer) listOZ7qYn4.get(i10)).intValue(), this, nyeBEo().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) listOZ7qYn.get(i10)).intValue(), ((Integer) listOZ7qYn2.get(i10)).intValue(), ((Integer) listOZ7qYn3.get(i10)).intValue());
            }
            return spannableString;
        }
        return this.eszJ2B0a.getText();
    }

    public void e13FQ6() {
    }
}
