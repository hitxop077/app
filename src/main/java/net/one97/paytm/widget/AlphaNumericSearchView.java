package net.one97.paytm.widget;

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
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import net.one97.paytm.scannpay.R;
import net.one97.paytm.scannpay.databinding.LayoutAlphaNumericSearchBinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\b\u0007*\u0001K\u0018\u00002\u00020\u0001:\u0002OPB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u000eJ\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u000eJ\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u000eJ\u0015\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\u000eJ\u0017\u0010 \u001a\u00020\f2\b\b\u0001\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010\u0015J\u0017\u0010#\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020(¢\u0006\u0004\b+\u0010*J\r\u0010,\u001a\u00020\u0001¢\u0006\u0004\b,\u0010-J\r\u0010/\u001a\u00020.¢\u0006\u0004\b/\u00100R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0016\u0010<\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010;R\u0016\u0010@\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010;R\u001b\u0010D\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010\u001bR\u0016\u0010F\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010;R\u0016\u0010H\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010;R\u0016\u0010J\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010;R\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006Q"}, d2 = {"Lnet/one97/paytm/widget/AlphaNumericSearchView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "mContext", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "setTypeText", "", "nyeBEo", "(Z)V", "Lnet/one97/paytm/widget/AlphaNumericSearchView$MY3jR;", "defaultInputType", "setInputTypeDefault", "(Lnet/one97/paytm/widget/AlphaNumericSearchView$MY3jR;)V", "type", "setInputTypeNumeric", "(I)V", "setInputTypeAlpha", "b", "oyaOvpOs", "eImdmIyv", "isInEditMode", "()Z", "bsO5Vo", "mK94T", "eTQUrp", "drawableRes", "setLeftDrawable", "", "s", "setHint", "(Ljava/lang/CharSequence;)V", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "Landroid/widget/ImageView;", "getCrossIcon", "()Landroid/widget/ImageView;", "getKeypadIcon", "getParentView", "()Landroid/widget/LinearLayout;", "", "getText", "()Ljava/lang/String;", "Lnet/one97/paytm/scannpay/databinding/LayoutAlphaNumericSearchBinding;", "njNibPNp", "Lnet/one97/paytm/scannpay/databinding/LayoutAlphaNumericSearchBinding;", "binding", "vo5p9AUA", "I", "inputTypeText", "gmzPK", "inputTypeNumber", "zYD7SXW6", "Z", "showDrawableLeft", "xINpNt2d", "isEditable", "fdmP9GD", "isHideSuggestions", "vskcqLTQ", "Lkotlin/Lazy;", "getIgnoreHideSuggestion", "ignoreHideSuggestion", "pz7TsV", "keyPadEnable", "dNE3s", "showETCross", "i2VlO", "isCurrentTypeText", "net/one97/paytm/widget/AlphaNumericSearchView$LNd998w", "zigsCJW", "Lnet/one97/paytm/widget/AlphaNumericSearchView$LNd998w;", "textWatcher", "MY3jR", "AAnYcst", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlphaNumericSearchView extends LinearLayout {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean showETCross;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean isHideSuggestions;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int inputTypeNumber;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean isCurrentTypeText;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final LayoutAlphaNumericSearchBinding binding;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public boolean keyPadEnable;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public int inputTypeText;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy ignoreHideSuggestion;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean isEditable;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean showDrawableLeft;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final LNd998w textWatcher;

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
        alphaNumericSearchView.binding.etSearchView.setRawInputType(0);
    }

    private final boolean getIgnoreHideSuggestion() {
        return ((Boolean) this.ignoreHideSuggestion.getValue()).booleanValue();
    }

    public static final void mTWLV(AlphaNumericSearchView alphaNumericSearchView, View view) {
        alphaNumericSearchView.binding.etSearchView.setText("");
    }

    public static final boolean n84TFkA9() {
        return p454op.AAnYcst.zDWsfFRp().getBooleanFromGTM(ScanPayGtmKeys.kEY_IGNORE_HIDE_SUGGESTION, false);
    }

    public static final void q1ORKN(AlphaNumericSearchView alphaNumericSearchView, View view) {
        alphaNumericSearchView.getClass();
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
        alphaNumericSearchView.binding.etSearchView.setInputType(0);
    }

    public static final boolean uTIfLNK0(AlphaNumericSearchView alphaNumericSearchView, TextView textView, int i10, KeyEvent keyEvent) {
        alphaNumericSearchView.getClass();
        return true;
    }

    public static final void uYRSwDm(AlphaNumericSearchView alphaNumericSearchView, View view) {
        if (alphaNumericSearchView.isEditable) {
            alphaNumericSearchView.binding.etSearchView.requestFocus();
            p454op.AAnYcst.jAM6dcNA(alphaNumericSearchView.getContext(), alphaNumericSearchView.binding.etSearchView);
        }
    }

    public static final void wtGiK9b(boolean z10, AlphaNumericSearchView alphaNumericSearchView) {
        if (!z10) {
            alphaNumericSearchView.binding.etSearchView.setInputType(alphaNumericSearchView.inputTypeNumber);
            alphaNumericSearchView.binding.etSearchView.setRawInputType(alphaNumericSearchView.inputTypeNumber);
            return;
        }
        if (alphaNumericSearchView.isHideSuggestions && alphaNumericSearchView.getIgnoreHideSuggestion()) {
            alphaNumericSearchView.binding.etSearchView.setInputType(alphaNumericSearchView.inputTypeText | 524288);
            alphaNumericSearchView.binding.etSearchView.setRawInputType(alphaNumericSearchView.inputTypeText | 524288);
        } else if (alphaNumericSearchView.isHideSuggestions) {
            alphaNumericSearchView.binding.etSearchView.setInputType(144);
            alphaNumericSearchView.binding.etSearchView.setRawInputType(144);
        } else {
            alphaNumericSearchView.binding.etSearchView.setInputType(alphaNumericSearchView.inputTypeText);
            alphaNumericSearchView.binding.etSearchView.setRawInputType(alphaNumericSearchView.inputTypeText);
        }
    }

    public static final void yxejkub(AlphaNumericSearchView alphaNumericSearchView, View view) {
        if (alphaNumericSearchView.isEditable) {
            alphaNumericSearchView.binding.etSearchView.requestFocus();
            p454op.AAnYcst.jAM6dcNA(alphaNumericSearchView.getContext(), alphaNumericSearchView.binding.etSearchView);
        }
        int inputType = alphaNumericSearchView.binding.etSearchView.getInputType();
        int i10 = alphaNumericSearchView.inputTypeText;
        if (inputType == i10 || inputType == 144 || inputType == (i10 | 524288)) {
            if (alphaNumericSearchView.isEditable) {
                alphaNumericSearchView.binding.etSearchView.requestFocus();
                alphaNumericSearchView.binding.ivKeyPad.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(alphaNumericSearchView.getContext(), R.drawable.ic_abc_keypad));
                alphaNumericSearchView.nyeBEo(false);
                alphaNumericSearchView.binding.etSearchView.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
                return;
            }
            return;
        }
        if (inputType == alphaNumericSearchView.inputTypeNumber) {
            if (alphaNumericSearchView.isEditable) {
                alphaNumericSearchView.binding.etSearchView.requestFocus();
                alphaNumericSearchView.binding.ivKeyPad.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(alphaNumericSearchView.getContext(), R.drawable.ic_123_keypad));
                alphaNumericSearchView.nyeBEo(true);
                return;
            }
            return;
        }
        if (alphaNumericSearchView.isEditable) {
            alphaNumericSearchView.binding.etSearchView.requestFocus();
            alphaNumericSearchView.binding.ivKeyPad.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(alphaNumericSearchView.getContext(), R.drawable.ic_123_keypad));
            alphaNumericSearchView.nyeBEo(true);
        }
    }

    public final void bsO5Vo(boolean b10) {
        this.isEditable = b10;
        if (b10) {
            nyeBEo(this.isCurrentTypeText);
        } else {
            this.binding.etSearchView.post(new Runnable() { // from class: net.one97.paytm.widget.Bv3FS
                @Override // java.lang.Runnable
                public final void run() {
                    AlphaNumericSearchView.sMxPLer(this.njNibPNp);
                }
            });
            this.binding.etSearchView.post(new Runnable() { // from class: net.one97.paytm.widget.VVpVRy
                @Override // java.lang.Runnable
                public final void run() {
                    AlphaNumericSearchView.c1pvtY(this.njNibPNp);
                }
            });
        }
        this.binding.etSearchView.setFocusable(this.isEditable);
        this.binding.etSearchView.setFocusableInTouchMode(this.isEditable);
        this.binding.etSearchView.setCursorVisible(this.isEditable);
        this.binding.etSearchView.setLongClickable(this.isEditable);
    }

    public final void eImdmIyv(boolean b10) {
        this.isHideSuggestions = b10;
    }

    public final void eTQUrp(boolean b10) {
        Editable text;
        String string;
        String string2;
        if (b10 && !this.binding.etSearchView.isFocused()) {
            ImageView ivDrawableLeft = this.binding.ivDrawableLeft;
            Intrinsics.checkNotNullExpressionValue(ivDrawableLeft, "ivDrawableLeft");
            p454op.AAnYcst.rJCQt16(ivDrawableLeft, false, 1, null);
        }
        this.showDrawableLeft = b10;
        if (!b10 || (text = this.binding.etSearchView.getText()) == null || (string = text.toString()) == null || (string2 = StringsKt.trim((CharSequence) string).toString()) == null || string2.length() != 0 || this.binding.etSearchView.hasFocus()) {
            ImageView ivDrawableLeft2 = this.binding.ivDrawableLeft;
            Intrinsics.checkNotNullExpressionValue(ivDrawableLeft2, "ivDrawableLeft");
            p454op.AAnYcst.ivfTYNl(ivDrawableLeft2);
        } else {
            ImageView ivDrawableLeft3 = this.binding.ivDrawableLeft;
            Intrinsics.checkNotNullExpressionValue(ivDrawableLeft3, "ivDrawableLeft");
            p454op.AAnYcst.rJCQt16(ivDrawableLeft3, false, 1, null);
        }
    }

    public final ImageView getCrossIcon() {
        ImageView ivCross = this.binding.ivCross;
        Intrinsics.checkNotNullExpressionValue(ivCross, "ivCross");
        return ivCross;
    }

    public final EditText getEditText() {
        EditText etSearchView = this.binding.etSearchView;
        Intrinsics.checkNotNullExpressionValue(etSearchView, "etSearchView");
        return etSearchView;
    }

    public final ImageView getKeypadIcon() {
        ImageView ivKeyPad = this.binding.ivKeyPad;
        Intrinsics.checkNotNullExpressionValue(ivKeyPad, "ivKeyPad");
        return ivKeyPad;
    }

    public final LinearLayout getParentView() {
        LinearLayout rootViewSearch = this.binding.rootViewSearch;
        Intrinsics.checkNotNullExpressionValue(rootViewSearch, "rootViewSearch");
        return rootViewSearch;
    }

    public final String getText() {
        String string;
        String string2;
        Editable text = this.binding.etSearchView.getText();
        return (text == null || (string = text.toString()) == null || (string2 = StringsKt.trim((CharSequence) string).toString()) == null) ? "" : string2;
    }

    @Override // android.view.View
    public boolean isInEditMode() {
        return true;
    }

    public final void mK94T(boolean b10) {
        this.showETCross = b10;
    }

    public final void nyeBEo(final boolean setTypeText) {
        this.isCurrentTypeText = setTypeText;
        this.binding.etSearchView.post(new Runnable() { // from class: net.one97.paytm.widget.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                AlphaNumericSearchView.wtGiK9b(setTypeText, this);
            }
        });
    }

    public final void oyaOvpOs(boolean b10) {
        ImageView imageView;
        int i10;
        this.keyPadEnable = b10;
        if (b10 && this.binding.etSearchView.hasFocus()) {
            imageView = this.binding.ivKeyPad;
            i10 = 0;
        } else {
            imageView = this.binding.ivKeyPad;
            i10 = 8;
        }
        imageView.setVisibility(i10);
    }

    public final void setHint(CharSequence s10) {
        EditText editText = this.binding.etSearchView;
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
            nyeBEo(true);
            this.binding.ivKeyPad.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.ic_123_keypad));
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            nyeBEo(false);
            this.binding.ivKeyPad.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.ic_abc_keypad));
        }
    }

    public final void setInputTypeNumeric(int type) {
        this.inputTypeNumber = type;
    }

    public final void setLeftDrawable(int drawableRes) {
        this.binding.ivDrawableLeft.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), drawableRes));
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
        LayoutAlphaNumericSearchBinding layoutAlphaNumericSearchBindingInflate = LayoutAlphaNumericSearchBinding.inflate(LayoutInflater.from(mContext), this, true);
        Intrinsics.checkNotNullExpressionValue(layoutAlphaNumericSearchBindingInflate, "inflate(...)");
        this.binding = layoutAlphaNumericSearchBindingInflate;
        this.inputTypeText = 1;
        this.inputTypeNumber = 2;
        this.isEditable = true;
        this.ignoreHideSuggestion = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.widget.N1vNRFSd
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
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.AlphaNumericSearchView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        eImdmIyv(typedArrayObtainStyledAttributes.getBoolean(R.styleable.AlphaNumericSearchView_hideSuggestions, false));
        bsO5Vo(typedArrayObtainStyledAttributes.getBoolean(R.styleable.AlphaNumericSearchView_isEditable, true));
        mK94T(typedArrayObtainStyledAttributes.getBoolean(R.styleable.AlphaNumericSearchView_showCross, true));
        oyaOvpOs(typedArrayObtainStyledAttributes.getBoolean(R.styleable.AlphaNumericSearchView_enableKeypadSwitch, true));
        eTQUrp(typedArrayObtainStyledAttributes.getBoolean(R.styleable.AlphaNumericSearchView_showDrawableLeft, false));
        setHint(typedArrayObtainStyledAttributes.getString(R.styleable.AlphaNumericSearchView_hintText));
        setInputTypeAlpha(typedArrayObtainStyledAttributes.getInt(R.styleable.AlphaNumericSearchView_alphaInputType, this.inputTypeText));
        setInputTypeNumeric(typedArrayObtainStyledAttributes.getInt(R.styleable.AlphaNumericSearchView_numericInputType, this.inputTypeNumber));
        setInputTypeDefault(MY3jR.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.AlphaNumericSearchView_defaultInputType, 0)]);
        layoutAlphaNumericSearchBindingInflate.etSearchView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: net.one97.paytm.widget.XbU7b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                AlphaNumericSearchView.qLLw0g(this.njNibPNp, view, z10);
            }
        });
        layoutAlphaNumericSearchBindingInflate.etSearchView.addTextChangedListener(lNd998w);
        layoutAlphaNumericSearchBindingInflate.etSearchView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.widget.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlphaNumericSearchView.q1ORKN(this.njNibPNp, view);
            }
        });
        layoutAlphaNumericSearchBindingInflate.etSearchView.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: net.one97.paytm.widget.GU39Hcg
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                return AlphaNumericSearchView.uTIfLNK0(this.eszJ2B0a, textView, i11, keyEvent);
            }
        });
        layoutAlphaNumericSearchBindingInflate.ivDrawableLeft.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.widget.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlphaNumericSearchView.uYRSwDm(this.njNibPNp, view);
            }
        });
        layoutAlphaNumericSearchBindingInflate.ivKeyPad.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.widget.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlphaNumericSearchView.yxejkub(this.njNibPNp, view);
            }
        });
        layoutAlphaNumericSearchBindingInflate.ivCross.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.widget.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlphaNumericSearchView.mTWLV(this.njNibPNp, view);
            }
        });
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements TextWatcher {
        public LNd998w() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string;
            ImageView ivCross = AlphaNumericSearchView.this.binding.ivCross;
            Intrinsics.checkNotNullExpressionValue(ivCross, "ivCross");
            boolean z10 = false;
            if (AlphaNumericSearchView.this.showETCross) {
                if (((editable == null || (string = editable.toString()) == null) ? 0 : string.length()) > 0) {
                    z10 = true;
                }
            }
            p454op.AAnYcst.mTWLV(ivCross, z10);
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
