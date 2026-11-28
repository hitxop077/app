package com.paytm.android.pd.tomobile.widgets;

import Kc.N1vNRFSd;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.paytm.android.pd.tomobile.HicDZW;
import com.paytm.android.pd.tomobile.W7Cnq5;
import com.paytm.android.pd.tomobile.widgets.AlphaNumericSearchView;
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
import p760z3.Bv3FS;
import p760z3.NUIvmoc;
import p760z3.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001:\u0002YZB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\f2\b\b\u0001\u0010\u0015\u001a\u00020\u00062\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u000eJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010\u000eJ\u0015\u0010 \u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b \u0010\u000eJ\u0015\u0010!\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b!\u0010\u000eJ\u0015\u0010\"\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\"\u0010\u000eJ\u0017\u0010%\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J\r\u0010+\u001a\u00020*¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020*¢\u0006\u0004\b-\u0010,J\u000f\u0010.\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020#¢\u0006\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u00109\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108R\u0016\u0010=\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00108R\u001b\u0010B\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00108R\u0016\u0010F\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u00108R\u0016\u0010H\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00108R\u0017\u0010N\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010T\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010V\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010SR\u0014\u0010X\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010S¨\u0006["}, d2 = {"Lcom/paytm/android/pd/tomobile/widgets/AlphaNumericSearchView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "mContext", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "setTypeText", "", "wtGiK9b", "(Z)V", "mK94T", "()V", "Lcom/paytm/android/pd/tomobile/widgets/AlphaNumericSearchView$MY3jR;", "defaultInputType", "setInputTypeDefault", "(Lcom/paytm/android/pd/tomobile/widgets/AlphaNumericSearchView$MY3jR;)V", "drawableRes", "tint", "setLeftDrawable", "(ILjava/lang/Integer;)V", "type", "setInputTypeNumeric", "(I)V", "setInputTypeAlpha", "b", "oyaOvpOs", "eImdmIyv", "bsO5Vo", "eTQUrp", "nyeBEo", "", "s", "setHint", "(Ljava/lang/String;)V", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "Landroid/widget/ImageView;", "getCrossIcon", "()Landroid/widget/ImageView;", "getKeypadIcon", "getParentView", "()Landroid/widget/LinearLayout;", "getText", "()Ljava/lang/String;", "njNibPNp", "I", "inputTypeText", "vo5p9AUA", "inputTypeNumber", "gmzPK", "Z", "showDrawableLeft", "zYD7SXW6", "isEditable", "xINpNt2d", "isHideSuggestions", "fdmP9GD", "Lkotlin/Lazy;", "getIgnoreHideSuggestion", "()Z", "ignoreHideSuggestion", "vskcqLTQ", "keyPadEnable", "pz7TsV", "showETCross", "dNE3s", "isCurrentTypeText", "Landroid/text/TextWatcher;", "i2VlO", "Landroid/text/TextWatcher;", "getTextWatcher", "()Landroid/text/TextWatcher;", "textWatcher", "zigsCJW", "Landroid/widget/EditText;", "etSearchView", "ca3iT", "Landroid/widget/ImageView;", "ivDrawableLeft", "bBHqyf", "ivKeyPad", "xnFvJEz", "ivCross", "MY3jR", "AAnYcst", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlphaNumericSearchView extends LinearLayout {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final ImageView ivKeyPad;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final ImageView ivDrawableLeft;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean isCurrentTypeText;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy ignoreHideSuggestion;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean showDrawableLeft;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final TextWatcher textWatcher;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int inputTypeText;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean showETCross;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public int inputTypeNumber;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean keyPadEnable;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean isHideSuggestions;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final ImageView ivCross;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean isEditable;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final EditText etSearchView;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        ALPHA,
        NUMERIC;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AlphaNumericSearchView(Context mContext) {
        this(mContext, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
    }

    public static final void c1pvtY(AlphaNumericSearchView alphaNumericSearchView) {
        alphaNumericSearchView.etSearchView.setRawInputType(0);
    }

    private final boolean getIgnoreHideSuggestion() {
        return ((Boolean) this.ignoreHideSuggestion.getValue()).booleanValue();
    }

    public static final void jdF33N(boolean z10, AlphaNumericSearchView alphaNumericSearchView) {
        if (!z10) {
            alphaNumericSearchView.etSearchView.setRawInputType(alphaNumericSearchView.inputTypeNumber);
        } else if (alphaNumericSearchView.isHideSuggestions && alphaNumericSearchView.getIgnoreHideSuggestion()) {
            alphaNumericSearchView.etSearchView.setRawInputType(524288 | alphaNumericSearchView.inputTypeText);
        } else if (alphaNumericSearchView.isHideSuggestions) {
            alphaNumericSearchView.etSearchView.setRawInputType(144);
        } else {
            alphaNumericSearchView.etSearchView.setRawInputType(alphaNumericSearchView.inputTypeText);
        }
        alphaNumericSearchView.mK94T();
    }

    public static final void mTWLV(AlphaNumericSearchView alphaNumericSearchView, View view) {
        alphaNumericSearchView.etSearchView.setText("");
    }

    public static final boolean n84TFkA9() {
        return p760z3.RFQ3AA8.eszJ2B0a().aXYSYCVY().rJCQt16();
    }

    public static final boolean q1ORKN(AlphaNumericSearchView alphaNumericSearchView, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        alphaNumericSearchView.getClass();
        return false;
    }

    public static final void qLLw0g(AlphaNumericSearchView alphaNumericSearchView, View view, boolean z10) {
        alphaNumericSearchView.getClass();
        alphaNumericSearchView.oyaOvpOs(alphaNumericSearchView.keyPadEnable);
    }

    public static final /* synthetic */ AAnYcst rtsRj(AlphaNumericSearchView alphaNumericSearchView) {
        alphaNumericSearchView.getClass();
        return null;
    }

    public static final void sMxPLer(AlphaNumericSearchView alphaNumericSearchView) {
        alphaNumericSearchView.etSearchView.setInputType(0);
    }

    public static /* synthetic */ void setLeftDrawable$default(AlphaNumericSearchView alphaNumericSearchView, int i10, Integer num, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            num = null;
        }
        alphaNumericSearchView.setLeftDrawable(i10, num);
    }

    public static final boolean uTIfLNK0(AlphaNumericSearchView alphaNumericSearchView, TextView textView, int i10, KeyEvent keyEvent) {
        alphaNumericSearchView.getClass();
        return true;
    }

    public static final void uYRSwDm(AlphaNumericSearchView alphaNumericSearchView, View view) {
        if (alphaNumericSearchView.isEditable) {
            alphaNumericSearchView.etSearchView.requestFocus();
            HicDZW.eszJ2B0a.oyaOvpOs(alphaNumericSearchView.etSearchView);
        }
    }

    public static final void yxejkub(AlphaNumericSearchView alphaNumericSearchView, View view) {
        if (alphaNumericSearchView.isEditable) {
            alphaNumericSearchView.etSearchView.requestFocus();
            HicDZW.eszJ2B0a.oyaOvpOs(alphaNumericSearchView.etSearchView);
        }
        int inputType = alphaNumericSearchView.etSearchView.getInputType();
        int i10 = alphaNumericSearchView.inputTypeText;
        if (inputType == i10 || inputType == 144 || inputType == (i10 | 524288)) {
            if (alphaNumericSearchView.isEditable) {
                alphaNumericSearchView.etSearchView.requestFocus();
                alphaNumericSearchView.ivKeyPad.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(alphaNumericSearchView.getContext(), N1vNRFSd.keypad_abc));
                ImageView imageView = alphaNumericSearchView.ivKeyPad;
                Context context = alphaNumericSearchView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                imageView.setColorFilter(new PorterDuffColorFilter(W7Cnq5.mK94T(context, Kc.AAnYcst.iconPrimaryMedium), PorterDuff.Mode.SRC_IN));
                alphaNumericSearchView.wtGiK9b(false);
                return;
            }
            return;
        }
        if (inputType == alphaNumericSearchView.inputTypeNumber) {
            if (alphaNumericSearchView.isEditable) {
                alphaNumericSearchView.etSearchView.requestFocus();
                alphaNumericSearchView.ivKeyPad.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(alphaNumericSearchView.getContext(), N1vNRFSd.keypad_123));
                ImageView imageView2 = alphaNumericSearchView.ivKeyPad;
                Context context2 = alphaNumericSearchView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                imageView2.setColorFilter(new PorterDuffColorFilter(W7Cnq5.mK94T(context2, Kc.AAnYcst.iconPrimaryMedium), PorterDuff.Mode.SRC_IN));
                alphaNumericSearchView.wtGiK9b(true);
                return;
            }
            return;
        }
        if (alphaNumericSearchView.isEditable) {
            alphaNumericSearchView.etSearchView.requestFocus();
            alphaNumericSearchView.ivKeyPad.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(alphaNumericSearchView.getContext(), N1vNRFSd.keypad_123));
            ImageView imageView3 = alphaNumericSearchView.ivKeyPad;
            Context context3 = alphaNumericSearchView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            imageView3.setColorFilter(new PorterDuffColorFilter(W7Cnq5.mK94T(context3, Kc.AAnYcst.iconPrimaryMedium), PorterDuff.Mode.SRC_IN));
            alphaNumericSearchView.wtGiK9b(true);
        }
    }

    public final void bsO5Vo(boolean b10) {
        this.isEditable = b10;
        if (b10) {
            wtGiK9b(this.isCurrentTypeText);
        } else {
            this.etSearchView.post(new Runnable() { // from class: l4.HicDZW
                @Override // java.lang.Runnable
                public final void run() {
                    AlphaNumericSearchView.sMxPLer(this.njNibPNp);
                }
            });
            this.etSearchView.post(new Runnable() { // from class: l4.JQAVH
                @Override // java.lang.Runnable
                public final void run() {
                    AlphaNumericSearchView.c1pvtY(this.njNibPNp);
                }
            });
        }
        this.etSearchView.setFocusable(this.isEditable);
        this.etSearchView.setFocusableInTouchMode(this.isEditable);
        this.etSearchView.setCursorVisible(this.isEditable);
        this.etSearchView.setLongClickable(this.isEditable);
    }

    public final void eImdmIyv(boolean b10) {
        this.isHideSuggestions = b10;
    }

    public final void eTQUrp(boolean b10) {
        this.showETCross = b10;
    }

    /* JADX INFO: renamed from: getCrossIcon, reason: from getter */
    public final ImageView getIvCross() {
        return this.ivCross;
    }

    /* JADX INFO: renamed from: getEditText, reason: from getter */
    public final EditText getEtSearchView() {
        return this.etSearchView;
    }

    /* JADX INFO: renamed from: getKeypadIcon, reason: from getter */
    public final ImageView getIvKeyPad() {
        return this.ivKeyPad;
    }

    public final LinearLayout getParentView() {
        return (LinearLayout) findViewById(Bv3FS.rootViewSearch);
    }

    public final String getText() {
        return StringsKt.trim((CharSequence) this.etSearchView.getText().toString()).toString();
    }

    public final TextWatcher getTextWatcher() {
        return this.textWatcher;
    }

    public final void mK94T() {
        ((InputMethodManager) getContext().getSystemService(InputMethodManager.class)).restartInput(this.etSearchView);
    }

    public final void nyeBEo(boolean b10) {
        if (b10 && !this.etSearchView.isFocused()) {
            W7Cnq5.bsO5Vo(this.ivDrawableLeft, false, 1, null);
        }
        this.showDrawableLeft = b10;
        if (b10 && StringsKt.trim((CharSequence) this.etSearchView.getText().toString()).toString().length() == 0 && !this.etSearchView.hasFocus()) {
            W7Cnq5.bsO5Vo(this.ivDrawableLeft, false, 1, null);
        } else {
            W7Cnq5.rjljd6i(this.ivDrawableLeft);
        }
    }

    public final void oyaOvpOs(boolean b10) {
        this.keyPadEnable = b10;
        this.ivKeyPad.setVisibility(b10 && this.etSearchView.hasFocus() ? 0 : 8);
    }

    public final void setHint(String s10) {
        EditText editText = this.etSearchView;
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
        int i10 = RFQ3AA8.eszJ2B0a[defaultInputType.ordinal()];
        if (i10 == 1) {
            wtGiK9b(true);
            this.ivKeyPad.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), N1vNRFSd.keypad_123));
            ImageView imageView = this.ivKeyPad;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setColorFilter(new PorterDuffColorFilter(W7Cnq5.mK94T(context, Kc.AAnYcst.iconPrimaryMedium), PorterDuff.Mode.SRC_IN));
            return;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        wtGiK9b(false);
        this.ivKeyPad.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), N1vNRFSd.keypad_abc));
        ImageView imageView2 = this.ivKeyPad;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        imageView2.setColorFilter(new PorterDuffColorFilter(W7Cnq5.mK94T(context2, Kc.AAnYcst.iconPrimaryMedium), PorterDuff.Mode.SRC_IN));
    }

    public final void setInputTypeNumeric(int type) {
        this.inputTypeNumber = type;
    }

    public final void setLeftDrawable(int drawableRes, Integer tint) {
        this.ivDrawableLeft.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), drawableRes));
        if (tint != null) {
            this.ivDrawableLeft.setColorFilter(new PorterDuffColorFilter(tint.intValue(), PorterDuff.Mode.SRC_IN));
        } else {
            this.ivDrawableLeft.setColorFilter((ColorFilter) null);
        }
    }

    public final void wtGiK9b(final boolean setTypeText) {
        this.isCurrentTypeText = setTypeText;
        this.etSearchView.post(new Runnable() { // from class: l4.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                AlphaNumericSearchView.jdF33N(setTypeText, this);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AlphaNumericSearchView(Context mContext, AttributeSet attributeSet) {
        this(mContext, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
    }

    public /* synthetic */ AlphaNumericSearchView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlphaNumericSearchView(Context mContext, AttributeSet attributeSet, int i10) {
        super(mContext, attributeSet, i10);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.inputTypeText = 1;
        this.inputTypeNumber = 3;
        this.isEditable = true;
        this.ignoreHideSuggestion = LazyKt.lazy(new Function0() { // from class: l4.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AlphaNumericSearchView.n84TFkA9());
            }
        });
        this.keyPadEnable = true;
        this.showETCross = true;
        this.isCurrentTypeText = true;
        LNd998w lNd998w = new LNd998w();
        this.textWatcher = lNd998w;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, NUIvmoc.AlphaNumericSearchView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        View.inflate(getContext(), VVpVRy.mte_layout_alpha_numeric_search, this);
        EditText editText = (EditText) findViewById(Bv3FS.etSearchView);
        this.etSearchView = editText;
        ImageView imageView = (ImageView) findViewById(Bv3FS.ivDrawableLeft);
        this.ivDrawableLeft = imageView;
        ImageView imageView2 = (ImageView) findViewById(Bv3FS.ivKeyPad);
        this.ivKeyPad = imageView2;
        ImageView imageView3 = (ImageView) findViewById(Bv3FS.ivCross);
        this.ivCross = imageView3;
        eImdmIyv(typedArrayObtainStyledAttributes.getBoolean(NUIvmoc.AlphaNumericSearchView_hideSuggestions, false));
        bsO5Vo(typedArrayObtainStyledAttributes.getBoolean(NUIvmoc.AlphaNumericSearchView_isEditable, true));
        eTQUrp(typedArrayObtainStyledAttributes.getBoolean(NUIvmoc.AlphaNumericSearchView_showCross, true));
        oyaOvpOs(typedArrayObtainStyledAttributes.getBoolean(NUIvmoc.AlphaNumericSearchView_enableKeypadSwitch, true));
        nyeBEo(typedArrayObtainStyledAttributes.getBoolean(NUIvmoc.AlphaNumericSearchView_showDrawableLeft, false));
        setHint(typedArrayObtainStyledAttributes.getString(NUIvmoc.AlphaNumericSearchView_hintText));
        setInputTypeAlpha(typedArrayObtainStyledAttributes.getInt(NUIvmoc.AlphaNumericSearchView_alphaInputType, this.inputTypeText));
        setInputTypeNumeric(typedArrayObtainStyledAttributes.getInt(NUIvmoc.AlphaNumericSearchView_numericInputType, this.inputTypeNumber));
        setInputTypeDefault(MY3jR.values()[typedArrayObtainStyledAttributes.getInt(NUIvmoc.AlphaNumericSearchView_defaultInputType, 0)]);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: l4.RFQ3AA8
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                AlphaNumericSearchView.qLLw0g(this.njNibPNp, view, z10);
            }
        });
        editText.addTextChangedListener(lNd998w);
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: l4.LNd998w
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return AlphaNumericSearchView.q1ORKN(this.njNibPNp, view, motionEvent);
            }
        });
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: l4.N1vNRFSd
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                return AlphaNumericSearchView.uTIfLNK0(this.eszJ2B0a, textView, i11, keyEvent);
            }
        });
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: l4.XbU7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AlphaNumericSearchView.uYRSwDm(this.njNibPNp, view);
                }
            });
        }
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: l4.W7Cnq5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AlphaNumericSearchView.yxejkub(this.njNibPNp, view);
                }
            });
        }
        if (imageView3 != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: l4.GU39Hcg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AlphaNumericSearchView.mTWLV(this.njNibPNp, view);
                }
            });
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements TextWatcher {
        public LNd998w() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string;
            ImageView imageView = AlphaNumericSearchView.this.ivCross;
            boolean z10 = false;
            if (AlphaNumericSearchView.this.showETCross) {
                if (((editable == null || (string = editable.toString()) == null) ? 0 : string.length()) > 0) {
                    z10 = true;
                }
            }
            W7Cnq5.n84TFkA9(imageView, z10);
            AlphaNumericSearchView.rtsRj(AlphaNumericSearchView.this);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
