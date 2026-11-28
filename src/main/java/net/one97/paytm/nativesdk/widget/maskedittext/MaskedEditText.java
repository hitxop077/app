package net.one97.paytm.nativesdk.widget.maskedittext;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 f2\u00020\u00012\u00020\u0002:\u0002efB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0005\u0010\fJ\u0018\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0016J\u0010\u00104\u001a\u00020/2\u0006\u00105\u001a\u00020(H\u0016J\b\u00106\u001a\u00020/H\u0002J\b\u00107\u001a\u00020\u000bH\u0002J\b\u00108\u001a\u00020\u0014H\u0002J\u000e\u00109\u001a\u00020/2\u0006\u0010:\u001a\u00020\u0014J\u000e\u0010;\u001a\u00020/2\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010<\u001a\u0004\u0018\u00010\u0010J\u000e\u0010=\u001a\u00020/2\u0006\u0010>\u001a\u00020\u0014J\u0006\u0010?\u001a\u00020\u0010J\u000e\u0010@\u001a\u00020/2\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010A\u001a\u00020\u0012J\b\u0010B\u001a\u00020/H\u0002J\b\u0010C\u001a\u00020/H\u0002J(\u0010D\u001a\u00020/2\u0006\u0010E\u001a\u0002012\u0006\u0010F\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u000bH\u0016J\u0010\u0010I\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u000bH\u0002J(\u0010J\u001a\u00020/2\u0006\u0010E\u001a\u0002012\u0006\u0010F\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020\u000bH\u0016J\u0010\u0010L\u001a\u00020/2\u0006\u0010E\u001a\u00020MH\u0016J\u0006\u0010N\u001a\u00020\u0014J\u000e\u0010O\u001a\u00020/2\u0006\u0010\u0013\u001a\u00020\u0014J\u0018\u0010P\u001a\u00020/2\u0006\u0010Q\u001a\u00020\u000b2\u0006\u0010R\u001a\u00020\u000bH\u0014J\u0010\u0010S\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002J\u0010\u0010T\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020\u000bH\u0002J\u0010\u0010V\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020\u000bH\u0002J\b\u0010W\u001a\u00020\u000bH\u0002J\b\u0010X\u001a\u00020\u0010H\u0002J\b\u0010Y\u001a\u000201H\u0002J\u0018\u0010Z\u001a\u00020[2\u0006\u0010F\u001a\u00020\u000b2\u0006\u0010\\\u001a\u00020\u000bH\u0002J\u0010\u0010]\u001a\u00020\u00102\u0006\u0010^\u001a\u00020\u0010H\u0002J\u0010\u0010_\u001a\u00020\u00142\u0006\u0010`\u001a\u00020\u000bH\u0016J\u0010\u0010a\u001a\u00020\u00142\u0006\u0010b\u001a\u00020cH\u0016J\b\u0010d\u001a\u00020\u0014H\u0016R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u00020\u000bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010,\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-¨\u0006g"}, d2 = {"Lnet/one97/paytm/nativesdk/widget/maskedittext/MaskedEditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "Landroid/text/TextWatcher;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "onEditorActionListener", "Landroid/widget/TextView$OnEditorActionListener;", "mask", "", "charRepresentation", "", "keepHint", "", "rawToMask", "", "rawText", "Lnet/one97/paytm/nativesdk/widget/maskedittext/RawText;", "editingBefore", "editingOnChanged", "editingAfter", "maskToRaw", "selection", "initialized", "ignore", "maxRawLength", "getMaxRawLength", "()I", "setMaxRawLength", "(I)V", "lastValidMaskPosition", "selectionChanged", "focusChangeListener", "Landroid/view/View$OnFocusChangeListener;", "allowedChars", "deniedChars", "value", "isKeepingText", "()Z", "setText", "", "text", "", "type", "Landroid/widget/TextView$BufferType;", "setOnFocusChangeListener", "listener", "cleanUp", "findLastValidMaskPosition", "hasHint", "setShouldKeepText", "shouldKeepText", "setMask", "getMask", "setImeActionEnabled", "isEnabled", "getRawText", "setCharRepresentation", "getCharRepresentation", "generatePositionArrays", "init", "beforeTextChanged", "s", "start", "count", "after", "erasingStart", "onTextChanged", "before", "afterTextChanged", "Landroid/text/Editable;", "isKeepHint", "setKeepHint", "onSelectionChanged", "selStart", "selEnd", "fixSelection", "nextValidPosition", "currentPosition", "previousValidPosition", "lastValidPosition", "makeMaskedText", "makeMaskedTextWithHint", "calculateRange", "Lnet/one97/paytm/nativesdk/widget/maskedittext/Range;", "end", "clear", "string", "onTextContextMenuItem", "id", "onTouchEvent", GAUtil.EVENT, "Landroid/view/MotionEvent;", "isSuggestionsEnabled", "ActionModeCallbackInterceptor", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MaskedEditText extends AppCompatEditText implements TextWatcher {
    public static final String SPACE = " ";
    private String allowedChars;
    private char charRepresentation;
    private String deniedChars;
    private boolean editingAfter;
    private boolean editingBefore;
    private boolean editingOnChanged;
    private View.OnFocusChangeListener focusChangeListener;
    private boolean ignore;
    private boolean initialized;
    private boolean isKeepingText;
    private boolean keepHint;
    private int lastValidMaskPosition;
    private String mask;
    private int[] maskToRaw;
    private int maxRawLength;
    private final TextView.OnEditorActionListener onEditorActionListener;
    private RawText rawText;
    private int[] rawToMask;
    private int selection;
    private boolean selectionChanged;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/nativesdk/widget/maskedittext/MaskedEditText$ActionModeCallbackInterceptor;", "Landroid/view/ActionMode$Callback;", "<init>", "()V", "onCreateActionMode", "", "mode", "Landroid/view/ActionMode;", "menu", "Landroid/view/Menu;", "onPrepareActionMode", "onActionItemClicked", TooltipItemAddressModel.TYPE_ITEM, "Landroid/view/MenuItem;", "onDestroyActionMode", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ActionModeCallbackInterceptor implements ActionMode.Callback {
        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(item, "item");
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode mode, Menu menu) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(menu, "menu");
            menu.clear();
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(menu, "menu");
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaskedEditText(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.onEditorActionListener = new TextView.OnEditorActionListener() { // from class: net.one97.paytm.nativesdk.widget.maskedittext.AAnYcst
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                return MaskedEditText.onEditorActionListener$lambda$0(textView, i10, keyEvent);
            }
        };
        this.mask = "";
        this.rawToMask = new int[0];
        this.rawText = new RawText();
        this.maskToRaw = new int[0];
        init();
    }

    private final Range calculateRange(int start, int end) {
        int iPreviousValidPosition;
        RawText rawText;
        Range range = new Range();
        for (int i10 = start; i10 <= end && i10 < this.mask.length(); i10++) {
            if (this.maskToRaw[i10] != -1) {
                if (range.getStart() == -1) {
                    range.setStart(this.maskToRaw[i10]);
                }
                range.setEnd(this.maskToRaw[i10]);
            }
        }
        if (end == this.mask.length() && (rawText = this.rawText) != null) {
            range.setEnd(rawText.length());
        }
        if (range.getStart() == range.getEnd() && start < end && (iPreviousValidPosition = previousValidPosition(range.getStart() - 1)) < range.getStart()) {
            range.setStart(iPreviousValidPosition);
        }
        return range;
    }

    private final void cleanUp() {
        this.initialized = false;
        String str = this.mask;
        if (str == null || str.length() == 0) {
            return;
        }
        generatePositionArrays();
        if (!this.isKeepingText || this.rawText == null) {
            this.rawText = new RawText();
            int[] iArr = this.rawToMask;
            if (!(iArr.length == 0)) {
                this.selection = iArr[0];
            }
        }
        this.editingBefore = true;
        this.editingOnChanged = true;
        this.editingAfter = true;
        if (hasHint() && this.rawText.length() == 0) {
            setText(makeMaskedTextWithHint());
        } else {
            setText(makeMaskedText());
        }
        this.editingBefore = false;
        this.editingOnChanged = false;
        this.editingAfter = false;
        this.maxRawLength = this.maskToRaw[previousValidPosition(this.mask.length() - 1)] + 1;
        this.lastValidMaskPosition = findLastValidMaskPosition();
        this.initialized = true;
        super.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: net.one97.paytm.nativesdk.widget.maskedittext.MY3jR
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                MaskedEditText.cleanUp$lambda$1(this.njNibPNp, view, z10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cleanUp$lambda$1(MaskedEditText maskedEditText, View view, boolean z10) {
        View.OnFocusChangeListener onFocusChangeListener = maskedEditText.focusChangeListener;
        if (onFocusChangeListener != null && onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z10);
        }
        if (maskedEditText.hasFocus()) {
            maskedEditText.selectionChanged = false;
            maskedEditText.setSelection(maskedEditText.lastValidPosition());
        }
    }

    private final String clear(String string) {
        String str = this.deniedChars;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            char[] charArray = str.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            String strReplace$default = string;
            for (char c10 : charArray) {
                String string2 = Character.toString(c10);
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                strReplace$default = StringsKt.replace$default(strReplace$default, string2, "", false, 4, (Object) null);
            }
            string = strReplace$default;
        }
        if (this.allowedChars == null) {
            return string;
        }
        StringBuilder sb2 = new StringBuilder(string.length());
        char[] charArray2 = string.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray2, "toCharArray(...)");
        for (char c11 : charArray2) {
            String str2 = this.allowedChars;
            Intrinsics.checkNotNull(str2);
            if (StringsKt.contains$default((CharSequence) str2, (CharSequence) String.valueOf(c11), false, 2, (Object) null)) {
                sb2.append(c11);
            }
        }
        return sb2.toString();
    }

    private final int erasingStart(int start) {
        while (start > 0 && this.maskToRaw[start] == -1) {
            start--;
        }
        return start;
    }

    private final int findLastValidMaskPosition() {
        int length = this.maskToRaw.length - 1;
        if (length >= 0) {
            while (true) {
                int i10 = length - 1;
                if (this.maskToRaw[length] != -1) {
                    return length;
                }
                if (i10 >= 0) {
                    length = i10;
                }
            }
        }
        throw new RuntimeException("Mask must contain at least one representation char");
    }

    private final int fixSelection(int selection) {
        return selection > lastValidPosition() ? lastValidPosition() : nextValidPosition(selection);
    }

    private final void generatePositionArrays() {
        int[] iArr = new int[this.mask.length()];
        this.maskToRaw = new int[this.mask.length()];
        int length = this.mask.length();
        String str = "";
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = this.mask.charAt(i11);
            if (cCharAt == this.charRepresentation) {
                iArr[i10] = i11;
                this.maskToRaw[i11] = i10;
                i10++;
            } else {
                String string = Character.toString(cCharAt);
                Intrinsics.checkNotNull(string);
                if (!StringsKt.contains$default((CharSequence) str, (CharSequence) string, false, 2, (Object) null)) {
                    str = str + string;
                }
                this.maskToRaw[i11] = -1;
            }
        }
        if (StringsKt.indexOf$default((CharSequence) str, ' ', 0, false, 6, (Object) null) < 0) {
            str = str + " ";
        }
        Intrinsics.checkNotNullExpressionValue(str.toCharArray(), "toCharArray(...)");
        int[] iArr2 = new int[i10];
        this.rawToMask = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, i10);
    }

    private final boolean hasHint() {
        return getHint() != null;
    }

    private final void init() {
        addTextChangedListener(this);
    }

    private final int lastValidPosition() {
        return this.rawText.length() == this.maxRawLength ? this.rawToMask[this.rawText.length() - 1] + 1 : nextValidPosition(this.rawToMask[this.rawText.length()]);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    private final String makeMaskedText() {
        int length;
        if (this.rawToMask.length == 0) {
            length = this.mask.length();
        } else {
            int length2 = this.rawText.length();
            int[] iArr = this.rawToMask;
            if (length2 < iArr.length) {
                length = iArr[this.rawText.length()];
            } else {
                length = this.mask.length();
            }
        }
        char[] cArr = new char[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = this.maskToRaw[i10];
            if (i11 == -1) {
                cArr[i10] = this.mask.charAt(i10);
            } else {
                cArr[i10] = this.rawText.charAt(i11);
            }
        }
        return new String(cArr);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    private final CharSequence makeMaskedTextWithHint() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int[] iArr = this.rawToMask;
        if (!(iArr.length == 0)) {
            int i10 = iArr[0];
            int length = this.mask.length();
            for (int i11 = 0; i11 < length; i11++) {
                int i12 = this.maskToRaw[i11];
                if (i12 == -1) {
                    spannableStringBuilder.append(this.mask.charAt(i11));
                } else if (i12 < this.rawText.length()) {
                    spannableStringBuilder.append(this.rawText.charAt(i12));
                } else {
                    spannableStringBuilder.append(getHint().charAt(this.maskToRaw[i11]));
                }
                if (this.keepHint) {
                    int length2 = this.rawText.length();
                    int[] iArr2 = this.rawToMask;
                    if (length2 < iArr2.length && i11 >= iArr2[this.rawText.length()]) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(getCurrentHintTextColor()), i11, i11 + 1, 0);
                    } else if (this.keepHint && i11 >= i10) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(getCurrentHintTextColor()), i11, i11 + 1, 0);
                    }
                } else if (this.keepHint) {
                }
            }
        }
        return spannableStringBuilder;
    }

    private final int nextValidPosition(int currentPosition) {
        int i10;
        while (true) {
            i10 = this.lastValidMaskPosition;
            if (currentPosition >= i10 || this.maskToRaw[currentPosition] != -1) {
                break;
            }
            currentPosition++;
        }
        return currentPosition > i10 ? i10 + 1 : currentPosition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onEditorActionListener$lambda$0(TextView textView, int i10, KeyEvent keyEvent) {
        return true;
    }

    private final int previousValidPosition(int currentPosition) {
        while (currentPosition >= 0 && this.maskToRaw[currentPosition] == -1) {
            currentPosition--;
            if (currentPosition < 0) {
                return nextValidPosition(0);
            }
        }
        return currentPosition;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s10) {
        Intrinsics.checkNotNullParameter(s10, "s");
        if (!this.editingAfter && this.editingBefore && this.editingOnChanged) {
            this.editingAfter = true;
            if (hasHint() && (this.keepHint || this.rawText.length() == 0)) {
                setText(makeMaskedTextWithHint());
            } else {
                setText(makeMaskedText());
            }
            this.selectionChanged = false;
            setSelection(this.selection);
            this.editingBefore = false;
            this.editingOnChanged = false;
            this.editingAfter = false;
            this.ignore = false;
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
        RawText rawText;
        Intrinsics.checkNotNullParameter(s10, "s");
        if (this.editingBefore) {
            return;
        }
        this.editingBefore = true;
        if (start > this.lastValidMaskPosition) {
            this.ignore = true;
        }
        Range rangeCalculateRange = calculateRange(after == 0 ? erasingStart(start) : start, start + count);
        if (rangeCalculateRange.getStart() != -1 && (rawText = this.rawText) != null) {
            rawText.subtractFromString(rangeCalculateRange);
        }
        if (count > 0) {
            this.selection = previousValidPosition(start);
        }
    }

    public final char getCharRepresentation() {
        return this.charRepresentation;
    }

    public final String getMask() {
        return this.mask;
    }

    public final int getMaxRawLength() {
        return this.maxRawLength;
    }

    public final String getRawText() {
        RawText rawText = this.rawText;
        return rawText == null ? "" : rawText.getText();
    }

    /* JADX INFO: renamed from: isKeepHint, reason: from getter */
    public final boolean getKeepHint() {
        return this.keepHint;
    }

    /* JADX INFO: renamed from: isKeepingText, reason: from getter */
    public final boolean getIsKeepingText() {
        return this.isKeepingText;
    }

    @Override // android.widget.TextView
    public boolean isSuggestionsEnabled() {
        return false;
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int selStart, int selEnd) {
        if (getText() == null) {
            return;
        }
        if (this.initialized) {
            if (this.selectionChanged) {
                RawText rawText = this.rawText;
                if (rawText != null && selStart > rawText.length() - 1) {
                    int iFixSelection = fixSelection(selStart);
                    int iFixSelection2 = fixSelection(selEnd);
                    if (iFixSelection >= 0) {
                        Editable text = getText();
                        Intrinsics.checkNotNull(text);
                        if (iFixSelection2 < text.length()) {
                            setSelection(iFixSelection, iFixSelection2);
                        }
                    }
                }
            } else {
                selStart = fixSelection(selStart);
                selEnd = fixSelection(selEnd);
                Editable text2 = getText();
                Intrinsics.checkNotNull(text2);
                if (selStart > text2.length()) {
                    Editable text3 = getText();
                    Intrinsics.checkNotNull(text3);
                    selStart = text3.length();
                }
                if (selStart < 0) {
                    selStart = 0;
                }
                Editable text4 = getText();
                Intrinsics.checkNotNull(text4);
                if (selEnd > text4.length()) {
                    Editable text5 = getText();
                    Intrinsics.checkNotNull(text5);
                    selEnd = text5.length();
                }
                if (selEnd < 0) {
                    selEnd = 0;
                }
                setSelection(selStart, selEnd);
                this.selectionChanged = true;
            }
        }
        super.onSelectionChanged(selStart, selEnd);
    }

    @Override // android.widget.TextView, android.text.TextWatcher
    public void onTextChanged(CharSequence s10, int start, int before, int count) {
        Intrinsics.checkNotNullParameter(s10, "s");
        if (this.editingOnChanged || !this.editingBefore) {
            return;
        }
        this.editingOnChanged = true;
        if (!this.ignore && count > 0) {
            int[] iArr = this.maskToRaw;
            if (iArr.length == 0) {
                return;
            }
            if (this.rawToMask.length == 0) {
                return;
            }
            int i10 = iArr[nextValidPosition(start)];
            int iAddToString = this.rawText.addToString(clear(s10.subSequence(start, count + start).toString()), i10, this.maxRawLength);
            if (this.initialized) {
                int i11 = i10 + iAddToString;
                int[] iArr2 = this.rawToMask;
                this.selection = nextValidPosition(i11 < iArr2.length ? iArr2[i11] : this.lastValidMaskPosition + 1);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int id2) {
        if (id2 == 16908322 || id2 == 16908337) {
            return false;
        }
        return super.onTextContextMenuItem(id2);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            return super.onTouchEvent(event);
        } catch (ArrayIndexOutOfBoundsException unused) {
            return false;
        }
    }

    public final void setCharRepresentation(char charRepresentation) {
        this.charRepresentation = charRepresentation;
        cleanUp();
    }

    public final void setImeActionEnabled(boolean isEnabled) {
        setOnEditorActionListener(isEnabled ? this.onEditorActionListener : null);
    }

    public final void setKeepHint(boolean keepHint) {
        this.keepHint = keepHint;
        setText(getRawText());
    }

    public final void setMask(String mask) {
        Intrinsics.checkNotNullParameter(mask, "mask");
        this.mask = mask;
        cleanUp();
    }

    public final void setMaxRawLength(int i10) {
        this.maxRawLength = i10;
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.focusChangeListener = listener;
    }

    public final void setShouldKeepText(boolean shouldKeepText) {
        this.isKeepingText = shouldKeepText;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(type, "type");
        super.setText(text, type);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaskedEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        TextView.OnEditorActionListener onEditorActionListener = new TextView.OnEditorActionListener() { // from class: net.one97.paytm.nativesdk.widget.maskedittext.AAnYcst
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                return MaskedEditText.onEditorActionListener$lambda$0(textView, i10, keyEvent);
            }
        };
        this.onEditorActionListener = onEditorActionListener;
        String string = "";
        this.mask = "";
        this.rawToMask = new int[0];
        this.rawText = new RawText();
        this.maskToRaw = new int[0];
        init();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MaskedEditText);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int i10 = R.styleable.MaskedEditText_mask;
        if (typedArrayObtainStyledAttributes.getString(i10) != null) {
            string = typedArrayObtainStyledAttributes.getString(i10);
            Intrinsics.checkNotNull(string);
        }
        this.mask = string;
        this.allowedChars = typedArrayObtainStyledAttributes.getString(R.styleable.MaskedEditText_allowed_chars);
        this.deniedChars = typedArrayObtainStyledAttributes.getString(R.styleable.MaskedEditText_denied_chars);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MaskedEditText_enable_ime_action, false);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.MaskedEditText_char_representation);
        this.charRepresentation = string2 == null ? '#' : string2.charAt(0);
        this.keepHint = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MaskedEditText_keep_hint, false);
        cleanUp();
        if (!z10) {
            setOnEditorActionListener(onEditorActionListener);
        } else {
            setOnEditorActionListener(null);
        }
        setCustomSelectionActionModeCallback(new ActionModeCallbackInterceptor());
        setLongClickable(false);
        setTextIsSelectable(false);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaskedEditText(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.onEditorActionListener = new TextView.OnEditorActionListener() { // from class: net.one97.paytm.nativesdk.widget.maskedittext.AAnYcst
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                return MaskedEditText.onEditorActionListener$lambda$0(textView, i11, keyEvent);
            }
        };
        this.mask = "";
        this.rawToMask = new int[0];
        this.rawText = new RawText();
        this.maskToRaw = new int[0];
        init();
    }
}
