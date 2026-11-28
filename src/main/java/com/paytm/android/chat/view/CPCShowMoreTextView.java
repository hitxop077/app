package com.paytm.android.chat.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.paytm.android.chat.IMpOqqn;
import com.paytm.android.chat.NUIvmoc;
import com.paytm.android.chat.view.CPCShowMoreTextView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 =2\u00020\u0001:\u0003>?@B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\tJ\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010 R*\u0010.\u001a\u00020&2\u0006\u0010'\u001a\u00020&8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0016\u00101\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0014\u00105\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0019R$\u00107\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006A"}, d2 = {"Lcom/paytm/android/chat/view/CPCShowMoreTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "rJCQt16", "()V", "", "text", "Landroid/widget/TextView$BufferType;", "type", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "uTIfLNK0", "uYRSwDm", "rjljd6i", "mTWLV", "", "q1ORKN", "()Z", "maxLine", "", "readMoreText", "zPJpxWz", "(ILjava/lang/String;)I", "njNibPNp", "I", "readMoreMaxLine", "vo5p9AUA", "Ljava/lang/String;", "gmzPK", "readMoreColor", "Lcom/paytm/android/chat/view/CPCShowMoreTextView$RFQ3AA8;", "value", "zYD7SXW6", "Lcom/paytm/android/chat/view/CPCShowMoreTextView$RFQ3AA8;", "getState", "()Lcom/paytm/android/chat/view/CPCShowMoreTextView$RFQ3AA8;", "setState", "(Lcom/paytm/android/chat/view/CPCShowMoreTextView$RFQ3AA8;)V", "state", "xINpNt2d", "Ljava/lang/CharSequence;", "originalText", "fdmP9GD", "collapseText", "qLLw0g", "isExpanded", "Lcom/paytm/android/chat/view/CPCShowMoreTextView$MY3jR;", "changeListener", "Lcom/paytm/android/chat/view/CPCShowMoreTextView$MY3jR;", "getChangeListener", "()Lcom/paytm/android/chat/view/CPCShowMoreTextView$MY3jR;", "setChangeListener", "(Lcom/paytm/android/chat/view/CPCShowMoreTextView$MY3jR;)V", "vskcqLTQ", "RFQ3AA8", "MY3jR", "AAnYcst", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CPCShowMoreTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public CharSequence collapseText;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int readMoreColor;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int readMoreMaxLine;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String readMoreText;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public CharSequence originalText;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public RFQ3AA8 state;
    public static final int pz7TsV = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class LNd998w {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RFQ3AA8.values().length];
            try {
                iArr[RFQ3AA8.EXPANDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RFQ3AA8.COLLAPSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements View.OnLayoutChangeListener {
        public N1vNRFSd() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            CPCShowMoreTextView cPCShowMoreTextView = CPCShowMoreTextView.this;
            cPCShowMoreTextView.post(cPCShowMoreTextView.new XbU7b());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        EXPANDED,
        COLLAPSED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<RFQ3AA8> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Runnable {
        public XbU7b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            CPCShowMoreTextView.this.mTWLV();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CPCShowMoreTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final boolean qLLw0g() {
        return this.state == RFQ3AA8.EXPANDED;
    }

    private final void rJCQt16() {
        int i10 = LNd998w.eszJ2B0a[this.state.ordinal()];
        if (i10 != 1 && i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        rjljd6i();
    }

    public static final void yxejkub(CPCShowMoreTextView cPCShowMoreTextView, View view) {
        cPCShowMoreTextView.rJCQt16();
    }

    public final MY3jR getChangeListener() {
        return null;
    }

    public final RFQ3AA8 getState() {
        return this.state;
    }

    public final void mTWLV() {
        if (q1ORKN()) {
            return;
        }
        CharSequence text = getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        this.originalText = text;
        String string = this.originalText.subSequence(0, (getLayout().getLineVisibleEnd(this.readMoreMaxLine - 1) - 1) - zPJpxWz(this.readMoreMaxLine, this.readMoreText)).toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string);
        spannableStringBuilder.append((CharSequence) this.readMoreText, 0, 3);
        StyleSpan styleSpan = new StyleSpan(1);
        int length = spannableStringBuilder.length();
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(this.readMoreColor);
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) this.readMoreText, 3, 12);
        spannableStringBuilder.setSpan(foregroundColorSpan, length2, spannableStringBuilder.length(), 17);
        spannableStringBuilder.setSpan(styleSpan, length, spannableStringBuilder.length(), 17);
        SpannedString spannedString = new SpannedString(spannableStringBuilder);
        this.collapseText = spannedString;
        setText(spannedString);
    }

    public final boolean q1ORKN() {
        return getVisibility() == 4 || getLineCount() <= this.readMoreMaxLine || qLLw0g() || getText() == null || Intrinsics.areEqual(getText(), this.collapseText);
    }

    public final void rjljd6i() {
        if (qLLw0g() || this.originalText.length() == 0) {
            return;
        }
        setState(RFQ3AA8.EXPANDED);
    }

    public final void setState(RFQ3AA8 value) {
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(value, "value");
        this.state = value;
        int i10 = LNd998w.eszJ2B0a[value.ordinal()];
        if (i10 == 1) {
            charSequence = this.originalText;
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            charSequence = this.collapseText;
        }
        setText(charSequence);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        super.setText(text, type);
        if (!isLaidOut() || isLayoutRequested()) {
            addOnLayoutChangeListener(new N1vNRFSd());
        } else {
            post(new XbU7b());
        }
    }

    public final void uTIfLNK0(Context context, AttributeSet attrs, int defStyleAttr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, IMpOqqn.CPCShowMoreTextView, defStyleAttr, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.readMoreMaxLine = typedArrayObtainStyledAttributes.getInt(IMpOqqn.CPCShowMoreTextView_readMoreMaxLine, this.readMoreMaxLine);
        String string = typedArrayObtainStyledAttributes.getString(IMpOqqn.CPCShowMoreTextView_readMoreText);
        if (string == null) {
            string = this.readMoreText;
        }
        this.readMoreText = string;
        this.readMoreColor = typedArrayObtainStyledAttributes.getColor(IMpOqqn.CPCShowMoreTextView_readMoreColor, this.readMoreColor);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void uYRSwDm() {
        super.setOnClickListener(new View.OnClickListener() { // from class: m3.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CPCShowMoreTextView.yxejkub(this.njNibPNp, view);
            }
        });
    }

    public final int zPJpxWz(int maxLine, String readMoreText) {
        String strSubstring;
        int lineVisibleEnd = getLayout().getLineVisibleEnd(maxLine - 2) + 1;
        int lineVisibleEnd2 = getLayout().getLineVisibleEnd(maxLine - 1);
        CharSequence text = getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        String string = text.subSequence(lineVisibleEnd, lineVisibleEnd2).toString();
        Rect rect = new Rect();
        getPaint().getTextBounds(string, 0, string.length(), rect);
        int i10 = -1;
        do {
            i10++;
            int length = string.length() - i10;
            if (length != -1) {
                strSubstring = string.substring(0, length);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = string;
            }
            String str = strSubstring + readMoreText;
            getPaint().getTextBounds(str, 0, str.length(), rect);
        } while (rect.width() > getWidth());
        return i10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CPCShowMoreTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CPCShowMoreTextView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CPCShowMoreTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.readMoreMaxLine = 2;
        this.readMoreText = "...Show More";
        this.readMoreColor = fc6oya3h.RFQ3AA8.eLbhX59K(context, NUIvmoc.chat_color_5482e5);
        this.state = RFQ3AA8.COLLAPSED;
        this.originalText = "";
        this.collapseText = "";
        uTIfLNK0(context, attributeSet, i10);
        uYRSwDm();
    }

    public final void setChangeListener(MY3jR mY3jR) {
    }
}
