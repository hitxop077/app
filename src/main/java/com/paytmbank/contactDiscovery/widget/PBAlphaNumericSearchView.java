package com.paytmbank.contactDiscovery.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.paytmbank.contactDiscovery.contact.communicator.ContactInterface;
import com.paytmbank.contactDiscovery.widget.PBAlphaNumericSearchView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p072c8.BgOcqi;
import p072c8.O0DWnU;
import p072c8.PxxW8Q1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\b\b*\u0001[\u0018\u00002\u00020\u0001:\u0003_`aB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u000eJ\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u000eJ\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u000eJ\u0015\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u000eJ\u0017\u0010 \u001a\u00020\f2\b\b\u0001\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010\u0015J\u0017\u0010#\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020(¢\u0006\u0004\b+\u0010*J\r\u0010,\u001a\u00020\u0001¢\u0006\u0004\b,\u0010-J\r\u0010/\u001a\u00020.¢\u0006\u0004\b/\u00100J\u0015\u00103\u001a\u00020\f2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020\f2\u0006\u00102\u001a\u000205¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\f¢\u0006\u0004\b8\u00109R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010@\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010H\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010ER\u0016\u0010K\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010JR\u0016\u0010O\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010JR\u001d\u0010T\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u0016\u0010V\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010JR\u0016\u0010X\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010JR\u0016\u0010Z\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010JR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006b"}, d2 = {"Lcom/paytmbank/contactDiscovery/widget/PBAlphaNumericSearchView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "mContext", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "setTypeText", "", "n84TFkA9", "(Z)V", "Lcom/paytmbank/contactDiscovery/widget/PBAlphaNumericSearchView$MY3jR;", "defaultInputType", "setInputTypeDefault", "(Lcom/paytmbank/contactDiscovery/widget/PBAlphaNumericSearchView$MY3jR;)V", "type", "setInputTypeNumeric", "(I)V", "setInputTypeAlpha", "b", "dUI84", "mTWLV", "isInEditMode", "()Z", "q1ORKN", "jAM6dcNA", "oyaOvpOs", "drawableRes", "setLeftDrawable", "", "s", "setHint", "(Ljava/lang/CharSequence;)V", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "Landroid/widget/ImageView;", "getCrossIcon", "()Landroid/widget/ImageView;", "getKeypadIcon", "getParentView", "()Landroid/widget/LinearLayout;", "", "getText", "()Ljava/lang/String;", "Lcom/paytmbank/contactDiscovery/widget/PBAlphaNumericSearchView$RFQ3AA8;", "l", "zDWsfFRp", "(Lcom/paytmbank/contactDiscovery/widget/PBAlphaNumericSearchView$RFQ3AA8;)V", "Lcom/paytmbank/contactDiscovery/widget/PBAlphaNumericSearchView$AAnYcst;", "eLbhX59K", "(Lcom/paytmbank/contactDiscovery/widget/PBAlphaNumericSearchView$AAnYcst;)V", "zPJpxWz", "()V", "Lc8/AAnYcst;", "njNibPNp", "Lc8/AAnYcst;", "binding", "vo5p9AUA", "Lcom/paytmbank/contactDiscovery/widget/PBAlphaNumericSearchView$RFQ3AA8;", "textChangeListener", "gmzPK", "Lcom/paytmbank/contactDiscovery/widget/PBAlphaNumericSearchView$AAnYcst;", "keypadIconClickListener", "zYD7SXW6", "I", "inputTypeText", "xINpNt2d", "inputTypeNumber", "fdmP9GD", "Z", "showDrawableLeft", "vskcqLTQ", "isEditable", "pz7TsV", "isHideSuggestions", "dNE3s", "Lkotlin/Lazy;", "getIgnoreHideSuggestion", "()Ljava/lang/Boolean;", "ignoreHideSuggestion", "i2VlO", "keyPadEnable", "zigsCJW", "showETCross", "ca3iT", "isCurrentTypeText", "com/paytmbank/contactDiscovery/widget/PBAlphaNumericSearchView$N1vNRFSd", "bBHqyf", "Lcom/paytmbank/contactDiscovery/widget/PBAlphaNumericSearchView$N1vNRFSd;", "textWatcher", "MY3jR", "RFQ3AA8", "AAnYcst", "contactdiscovery_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PBAlphaNumericSearchView extends LinearLayout {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final N1vNRFSd textWatcher;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public boolean isCurrentTypeText;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy ignoreHideSuggestion;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean showDrawableLeft;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AAnYcst keypadIconClickListener;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean keyPadEnable;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public p072c8.AAnYcst binding;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean isHideSuggestions;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public RFQ3AA8 textChangeListener;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean isEditable;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int inputTypeNumber;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int inputTypeText;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public boolean showETCross;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eszJ2B0a(View view, boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class LNd998w {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MY3jR.values().length];
            try {
                iArr[MY3jR.ALPHA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MY3jR.NUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        ALPHA,
        NUMERIC;


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries f1852d = EnumEntriesKt.enumEntries(a());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void afterTextChanged(Editable editable);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PBAlphaNumericSearchView(Context mContext) {
        this(mContext, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
    }

    public static final Boolean aXYSYCVY() {
        ContactInterface contactInterfaceAXYSYCVY = PxxW8Q1.aXYSYCVY();
        if (contactInterfaceAXYSYCVY != null) {
            return Boolean.valueOf(contactInterfaceAXYSYCVY.getBooleanFromGTM("pb_ignore_hide_suggestion", false));
        }
        return null;
    }

    private final Boolean getIgnoreHideSuggestion() {
        return (Boolean) this.ignoreHideSuggestion.getValue();
    }

    public static final void ivfTYNl(PBAlphaNumericSearchView pBAlphaNumericSearchView, View view) {
        pBAlphaNumericSearchView.getClass();
    }

    public static final void oZ7qYn(boolean z10, PBAlphaNumericSearchView pBAlphaNumericSearchView) {
        p072c8.AAnYcst aAnYcst = null;
        if (!z10) {
            p072c8.AAnYcst aAnYcst2 = pBAlphaNumericSearchView.binding;
            if (aAnYcst2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst2 = null;
            }
            aAnYcst2.vo5p9AUA.setInputType(pBAlphaNumericSearchView.inputTypeNumber);
            p072c8.AAnYcst aAnYcst3 = pBAlphaNumericSearchView.binding;
            if (aAnYcst3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aAnYcst = aAnYcst3;
            }
            aAnYcst.vo5p9AUA.setRawInputType(pBAlphaNumericSearchView.inputTypeNumber);
            return;
        }
        if (pBAlphaNumericSearchView.isHideSuggestions && Intrinsics.areEqual(pBAlphaNumericSearchView.getIgnoreHideSuggestion(), Boolean.TRUE)) {
            p072c8.AAnYcst aAnYcst4 = pBAlphaNumericSearchView.binding;
            if (aAnYcst4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst4 = null;
            }
            aAnYcst4.vo5p9AUA.setInputType(pBAlphaNumericSearchView.inputTypeText | 524288);
            p072c8.AAnYcst aAnYcst5 = pBAlphaNumericSearchView.binding;
            if (aAnYcst5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aAnYcst = aAnYcst5;
            }
            aAnYcst.vo5p9AUA.setRawInputType(pBAlphaNumericSearchView.inputTypeText | 524288);
            return;
        }
        if (pBAlphaNumericSearchView.isHideSuggestions) {
            p072c8.AAnYcst aAnYcst6 = pBAlphaNumericSearchView.binding;
            if (aAnYcst6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst6 = null;
            }
            aAnYcst6.vo5p9AUA.setInputType(144);
            p072c8.AAnYcst aAnYcst7 = pBAlphaNumericSearchView.binding;
            if (aAnYcst7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aAnYcst = aAnYcst7;
            }
            aAnYcst.vo5p9AUA.setRawInputType(144);
            return;
        }
        p072c8.AAnYcst aAnYcst8 = pBAlphaNumericSearchView.binding;
        if (aAnYcst8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst8 = null;
        }
        aAnYcst8.vo5p9AUA.setInputType(pBAlphaNumericSearchView.inputTypeText);
        p072c8.AAnYcst aAnYcst9 = pBAlphaNumericSearchView.binding;
        if (aAnYcst9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aAnYcst = aAnYcst9;
        }
        aAnYcst.vo5p9AUA.setRawInputType(pBAlphaNumericSearchView.inputTypeText);
    }

    public static final void osx7Pl0E(PBAlphaNumericSearchView pBAlphaNumericSearchView, View view, boolean z10) {
        pBAlphaNumericSearchView.getClass();
        pBAlphaNumericSearchView.dUI84(pBAlphaNumericSearchView.keyPadEnable);
    }

    public static final void qLLw0g(PBAlphaNumericSearchView pBAlphaNumericSearchView, View view) {
        p072c8.AAnYcst aAnYcst = null;
        if (pBAlphaNumericSearchView.isEditable) {
            p072c8.AAnYcst aAnYcst2 = pBAlphaNumericSearchView.binding;
            if (aAnYcst2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst2 = null;
            }
            aAnYcst2.vo5p9AUA.requestFocus();
            Context context = pBAlphaNumericSearchView.getContext();
            p072c8.AAnYcst aAnYcst3 = pBAlphaNumericSearchView.binding;
            if (aAnYcst3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst3 = null;
            }
            PxxW8Q1.zDWsfFRp(context, aAnYcst3.vo5p9AUA);
        }
        p072c8.AAnYcst aAnYcst4 = pBAlphaNumericSearchView.binding;
        if (aAnYcst4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst4 = null;
        }
        int inputType = aAnYcst4.vo5p9AUA.getInputType();
        int i10 = pBAlphaNumericSearchView.inputTypeText;
        if (inputType == i10 || inputType == 144 || inputType == (i10 | 524288)) {
            if (pBAlphaNumericSearchView.isEditable) {
                p072c8.AAnYcst aAnYcst5 = pBAlphaNumericSearchView.binding;
                if (aAnYcst5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aAnYcst5 = null;
                }
                aAnYcst5.vo5p9AUA.requestFocus();
                p072c8.AAnYcst aAnYcst6 = pBAlphaNumericSearchView.binding;
                if (aAnYcst6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aAnYcst6 = null;
                }
                aAnYcst6.xINpNt2d.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(pBAlphaNumericSearchView.getContext(), O0DWnU.pb_ic_abc_keypad));
                pBAlphaNumericSearchView.n84TFkA9(false);
                p072c8.AAnYcst aAnYcst7 = pBAlphaNumericSearchView.binding;
                if (aAnYcst7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    aAnYcst = aAnYcst7;
                }
                aAnYcst.vo5p9AUA.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
            }
            AAnYcst aAnYcst8 = pBAlphaNumericSearchView.keypadIconClickListener;
            if (aAnYcst8 != null) {
                aAnYcst8.eszJ2B0a(view, false);
                return;
            }
            return;
        }
        if (inputType == pBAlphaNumericSearchView.inputTypeNumber) {
            if (pBAlphaNumericSearchView.isEditable) {
                p072c8.AAnYcst aAnYcst9 = pBAlphaNumericSearchView.binding;
                if (aAnYcst9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aAnYcst9 = null;
                }
                aAnYcst9.vo5p9AUA.requestFocus();
                p072c8.AAnYcst aAnYcst10 = pBAlphaNumericSearchView.binding;
                if (aAnYcst10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    aAnYcst = aAnYcst10;
                }
                aAnYcst.xINpNt2d.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(pBAlphaNumericSearchView.getContext(), O0DWnU.pb_ic_123_keypad));
                pBAlphaNumericSearchView.n84TFkA9(true);
            }
            AAnYcst aAnYcst11 = pBAlphaNumericSearchView.keypadIconClickListener;
            if (aAnYcst11 != null) {
                aAnYcst11.eszJ2B0a(view, true);
                return;
            }
            return;
        }
        if (pBAlphaNumericSearchView.isEditable) {
            p072c8.AAnYcst aAnYcst12 = pBAlphaNumericSearchView.binding;
            if (aAnYcst12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst12 = null;
            }
            aAnYcst12.vo5p9AUA.requestFocus();
            p072c8.AAnYcst aAnYcst13 = pBAlphaNumericSearchView.binding;
            if (aAnYcst13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aAnYcst = aAnYcst13;
            }
            aAnYcst.xINpNt2d.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(pBAlphaNumericSearchView.getContext(), O0DWnU.pb_ic_123_keypad));
            pBAlphaNumericSearchView.n84TFkA9(true);
        }
        AAnYcst aAnYcst14 = pBAlphaNumericSearchView.keypadIconClickListener;
        if (aAnYcst14 != null) {
            aAnYcst14.eszJ2B0a(view, true);
        }
    }

    public static final void rJCQt16(PBAlphaNumericSearchView pBAlphaNumericSearchView) {
        p072c8.AAnYcst aAnYcst = pBAlphaNumericSearchView.binding;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        aAnYcst.vo5p9AUA.setInputType(0);
    }

    public static final boolean rjljd6i(PBAlphaNumericSearchView pBAlphaNumericSearchView, TextView textView, int i10, KeyEvent keyEvent) {
        pBAlphaNumericSearchView.getClass();
        return true;
    }

    public static final void rtsRj(PBAlphaNumericSearchView pBAlphaNumericSearchView) {
        p072c8.AAnYcst aAnYcst = pBAlphaNumericSearchView.binding;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        aAnYcst.vo5p9AUA.setRawInputType(0);
    }

    public static final void yxejkub(PBAlphaNumericSearchView pBAlphaNumericSearchView, View view) {
        p072c8.AAnYcst aAnYcst = pBAlphaNumericSearchView.binding;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        aAnYcst.vo5p9AUA.setText("");
    }

    public final void dUI84(boolean b10) {
        this.keyPadEnable = b10;
        p072c8.AAnYcst aAnYcst = null;
        if (b10) {
            p072c8.AAnYcst aAnYcst2 = this.binding;
            if (aAnYcst2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst2 = null;
            }
            if (aAnYcst2.vo5p9AUA.hasFocus()) {
                p072c8.AAnYcst aAnYcst3 = this.binding;
                if (aAnYcst3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    aAnYcst = aAnYcst3;
                }
                aAnYcst.xINpNt2d.setVisibility(0);
                return;
            }
        }
        p072c8.AAnYcst aAnYcst4 = this.binding;
        if (aAnYcst4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aAnYcst = aAnYcst4;
        }
        aAnYcst.xINpNt2d.setVisibility(8);
    }

    public final void eLbhX59K(AAnYcst l10) {
        Intrinsics.checkNotNullParameter(l10, "l");
        this.keypadIconClickListener = l10;
    }

    public final ImageView getCrossIcon() {
        p072c8.AAnYcst aAnYcst = this.binding;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        ImageView ivCross = aAnYcst.gmzPK;
        Intrinsics.checkNotNullExpressionValue(ivCross, "ivCross");
        return ivCross;
    }

    public final EditText getEditText() {
        p072c8.AAnYcst aAnYcst = this.binding;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        EditText etSearchView = aAnYcst.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(etSearchView, "etSearchView");
        return etSearchView;
    }

    public final ImageView getKeypadIcon() {
        p072c8.AAnYcst aAnYcst = this.binding;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        ImageView ivKeyPad = aAnYcst.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(ivKeyPad, "ivKeyPad");
        return ivKeyPad;
    }

    public final LinearLayout getParentView() {
        p072c8.AAnYcst aAnYcst = this.binding;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        LinearLayout rootViewSearch = aAnYcst.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(rootViewSearch, "rootViewSearch");
        return rootViewSearch;
    }

    public final String getText() {
        String string;
        String string2;
        p072c8.AAnYcst aAnYcst = this.binding;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        Editable text = aAnYcst.vo5p9AUA.getText();
        return (text == null || (string = text.toString()) == null || (string2 = StringsKt.trim((CharSequence) string).toString()) == null) ? "" : string2;
    }

    @Override // android.view.View
    public boolean isInEditMode() {
        return true;
    }

    public final void jAM6dcNA(boolean b10) {
        this.showETCross = b10;
    }

    public final void mTWLV(boolean b10) {
        this.isHideSuggestions = b10;
    }

    public final void n84TFkA9(final boolean setTypeText) {
        this.isCurrentTypeText = setTypeText;
        p072c8.AAnYcst aAnYcst = this.binding;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        aAnYcst.vo5p9AUA.post(new Runnable() { // from class: h8.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                PBAlphaNumericSearchView.oZ7qYn(setTypeText, this);
            }
        });
    }

    public final void oyaOvpOs(boolean b10) {
        String string;
        String string2;
        p072c8.AAnYcst aAnYcst = null;
        if (b10) {
            p072c8.AAnYcst aAnYcst2 = this.binding;
            if (aAnYcst2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst2 = null;
            }
            if (!aAnYcst2.vo5p9AUA.isFocused()) {
                p072c8.AAnYcst aAnYcst3 = this.binding;
                if (aAnYcst3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aAnYcst3 = null;
                }
                ImageView ivDrawableLeft = aAnYcst3.zYD7SXW6;
                Intrinsics.checkNotNullExpressionValue(ivDrawableLeft, "ivDrawableLeft");
                PxxW8Q1.oZ7qYn(ivDrawableLeft, false, 1, null);
            }
        }
        this.showDrawableLeft = b10;
        if (b10) {
            p072c8.AAnYcst aAnYcst4 = this.binding;
            if (aAnYcst4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst4 = null;
            }
            Editable text = aAnYcst4.vo5p9AUA.getText();
            if (text != null && (string = text.toString()) != null && (string2 = StringsKt.trim((CharSequence) string).toString()) != null && string2.length() == 0) {
                p072c8.AAnYcst aAnYcst5 = this.binding;
                if (aAnYcst5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    aAnYcst5 = null;
                }
                if (!aAnYcst5.vo5p9AUA.hasFocus()) {
                    p072c8.AAnYcst aAnYcst6 = this.binding;
                    if (aAnYcst6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        aAnYcst6 = null;
                    }
                    ImageView ivDrawableLeft2 = aAnYcst6.zYD7SXW6;
                    Intrinsics.checkNotNullExpressionValue(ivDrawableLeft2, "ivDrawableLeft");
                    PxxW8Q1.oZ7qYn(ivDrawableLeft2, false, 1, null);
                    return;
                }
            }
        }
        p072c8.AAnYcst aAnYcst7 = this.binding;
        if (aAnYcst7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aAnYcst = aAnYcst7;
        }
        ImageView ivDrawableLeft3 = aAnYcst.zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(ivDrawableLeft3, "ivDrawableLeft");
        PxxW8Q1.osx7Pl0E(ivDrawableLeft3);
    }

    public final void q1ORKN(boolean b10) {
        this.isEditable = b10;
        p072c8.AAnYcst aAnYcst = null;
        if (b10) {
            n84TFkA9(this.isCurrentTypeText);
        } else {
            p072c8.AAnYcst aAnYcst2 = this.binding;
            if (aAnYcst2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst2 = null;
            }
            aAnYcst2.vo5p9AUA.post(new Runnable() { // from class: h8.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() {
                    PBAlphaNumericSearchView.rJCQt16(this.njNibPNp);
                }
            });
            p072c8.AAnYcst aAnYcst3 = this.binding;
            if (aAnYcst3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst3 = null;
            }
            aAnYcst3.vo5p9AUA.post(new Runnable() { // from class: h8.HicDZW
                @Override // java.lang.Runnable
                public final void run() {
                    PBAlphaNumericSearchView.rtsRj(this.njNibPNp);
                }
            });
        }
        p072c8.AAnYcst aAnYcst4 = this.binding;
        if (aAnYcst4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst4 = null;
        }
        aAnYcst4.vo5p9AUA.setFocusable(this.isEditable);
        p072c8.AAnYcst aAnYcst5 = this.binding;
        if (aAnYcst5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst5 = null;
        }
        aAnYcst5.vo5p9AUA.setFocusableInTouchMode(this.isEditable);
        p072c8.AAnYcst aAnYcst6 = this.binding;
        if (aAnYcst6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst6 = null;
        }
        aAnYcst6.vo5p9AUA.setCursorVisible(this.isEditable);
        p072c8.AAnYcst aAnYcst7 = this.binding;
        if (aAnYcst7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aAnYcst = aAnYcst7;
        }
        aAnYcst.vo5p9AUA.setLongClickable(this.isEditable);
    }

    public final void setHint(CharSequence s10) {
        p072c8.AAnYcst aAnYcst = this.binding;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        EditText editText = aAnYcst.vo5p9AUA;
        if (s10 == null) {
            s10 = "";
        }
        editText.setHint(s10);
    }

    public final void setInputTypeAlpha(int type) {
        this.inputTypeText = type;
    }

    public final void setInputTypeDefault(MY3jR defaultInputType) {
        Intrinsics.checkNotNullParameter(defaultInputType, "defaultInputType");
        int i10 = LNd998w.eszJ2B0a[defaultInputType.ordinal()];
        p072c8.AAnYcst aAnYcst = null;
        if (i10 == 1) {
            n84TFkA9(true);
            p072c8.AAnYcst aAnYcst2 = this.binding;
            if (aAnYcst2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aAnYcst = aAnYcst2;
            }
            aAnYcst.xINpNt2d.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), O0DWnU.pb_ic_123_keypad));
            return;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        n84TFkA9(false);
        p072c8.AAnYcst aAnYcst3 = this.binding;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aAnYcst = aAnYcst3;
        }
        aAnYcst.xINpNt2d.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), O0DWnU.pb_ic_abc_keypad));
    }

    public final void setInputTypeNumeric(int type) {
        this.inputTypeNumber = type;
    }

    public final void setLeftDrawable(int drawableRes) {
        p072c8.AAnYcst aAnYcst = this.binding;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        aAnYcst.zYD7SXW6.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), drawableRes));
    }

    public final void zDWsfFRp(RFQ3AA8 l10) {
        Intrinsics.checkNotNullParameter(l10, "l");
        this.textChangeListener = l10;
    }

    public final void zPJpxWz() {
        p072c8.AAnYcst aAnYcst = this.binding;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        aAnYcst.vo5p9AUA.setText("");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PBAlphaNumericSearchView(Context mContext, AttributeSet attributeSet) {
        this(mContext, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
    }

    public /* synthetic */ PBAlphaNumericSearchView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PBAlphaNumericSearchView(Context mContext, AttributeSet attributeSet, int i10) {
        super(mContext, attributeSet, i10);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.inputTypeText = 1;
        this.inputTypeNumber = 2;
        this.isEditable = true;
        this.ignoreHideSuggestion = LazyKt.lazy(new Function0() { // from class: h8.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PBAlphaNumericSearchView.aXYSYCVY();
            }
        });
        this.keyPadEnable = true;
        this.showETCross = true;
        this.isCurrentTypeText = true;
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        this.textWatcher = n1vNRFSd;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, BgOcqi.BankContactAlphaNumericSearchView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.binding = p072c8.AAnYcst.aXYSYCVY(LayoutInflater.from(getContext()), this, true);
        mTWLV(typedArrayObtainStyledAttributes.getBoolean(BgOcqi.BankContactAlphaNumericSearchView_bankContactHideSuggestions, false));
        q1ORKN(typedArrayObtainStyledAttributes.getBoolean(BgOcqi.BankContactAlphaNumericSearchView_bankContactIsEditable, true));
        jAM6dcNA(typedArrayObtainStyledAttributes.getBoolean(BgOcqi.BankContactAlphaNumericSearchView_bankContactShowCross, true));
        dUI84(typedArrayObtainStyledAttributes.getBoolean(BgOcqi.BankContactAlphaNumericSearchView_bankContactEnableKeypadSwitch, true));
        oyaOvpOs(true);
        setHint(typedArrayObtainStyledAttributes.getString(BgOcqi.BankContactAlphaNumericSearchView_bankContactHintText));
        setInputTypeAlpha(typedArrayObtainStyledAttributes.getInt(BgOcqi.BankContactAlphaNumericSearchView_bankContactAlphaInputType, this.inputTypeText));
        setInputTypeNumeric(typedArrayObtainStyledAttributes.getInt(BgOcqi.BankContactAlphaNumericSearchView_bankContactNumericInputType, this.inputTypeNumber));
        setInputTypeDefault(MY3jR.values()[typedArrayObtainStyledAttributes.getInt(BgOcqi.BankContactAlphaNumericSearchView_bankContactDefaultInputType, 0)]);
        p072c8.AAnYcst aAnYcst = this.binding;
        p072c8.AAnYcst aAnYcst2 = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst = null;
        }
        aAnYcst.vo5p9AUA.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: h8.AAnYcst
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                PBAlphaNumericSearchView.osx7Pl0E(this.njNibPNp, view, z10);
            }
        });
        p072c8.AAnYcst aAnYcst3 = this.binding;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst3 = null;
        }
        aAnYcst3.vo5p9AUA.addTextChangedListener(n1vNRFSd);
        p072c8.AAnYcst aAnYcst4 = this.binding;
        if (aAnYcst4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst4 = null;
        }
        aAnYcst4.vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: h8.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PBAlphaNumericSearchView.ivfTYNl(this.njNibPNp, view);
            }
        });
        p072c8.AAnYcst aAnYcst5 = this.binding;
        if (aAnYcst5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst5 = null;
        }
        aAnYcst5.vo5p9AUA.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: h8.LNd998w
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                return PBAlphaNumericSearchView.rjljd6i(this.eszJ2B0a, textView, i11, keyEvent);
            }
        });
        p072c8.AAnYcst aAnYcst6 = this.binding;
        if (aAnYcst6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aAnYcst6 = null;
        }
        aAnYcst6.xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: h8.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PBAlphaNumericSearchView.qLLw0g(this.njNibPNp, view);
            }
        });
        p072c8.AAnYcst aAnYcst7 = this.binding;
        if (aAnYcst7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            aAnYcst2 = aAnYcst7;
        }
        aAnYcst2.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: h8.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PBAlphaNumericSearchView.yxejkub(this.njNibPNp, view);
            }
        });
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements TextWatcher {
        public N1vNRFSd() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string;
            p072c8.AAnYcst aAnYcst = PBAlphaNumericSearchView.this.binding;
            if (aAnYcst == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aAnYcst = null;
            }
            ImageView ivCross = aAnYcst.gmzPK;
            Intrinsics.checkNotNullExpressionValue(ivCross, "ivCross");
            boolean z10 = false;
            if (PBAlphaNumericSearchView.this.showETCross) {
                if (((editable == null || (string = editable.toString()) == null) ? 0 : string.length()) > 0) {
                    z10 = true;
                }
            }
            PxxW8Q1.q1ORKN(ivCross, z10);
            RFQ3AA8 rfq3aa8 = PBAlphaNumericSearchView.this.textChangeListener;
            if (rfq3aa8 != null) {
                rfq3aa8.afterTextChanged(editable);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
