package com.paytm.android.ebd.ui;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.textfield.TextInputEditText;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002$%B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0018\u0010\"\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006&"}, d2 = {"Lcom/paytm/android/ebd/ui/EBDTextInputEditText;", "Lcom/google/android/material/textfield/TextInputEditText;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/paytm/android/ebd/ui/EBDTextInputEditText$AAnYcst;", "listener", "", "setOnCutCopyPasteListener", "(Lcom/paytm/android/ebd/ui/EBDTextInputEditText$AAnYcst;)V", "", "enableCopy", "aXYSYCVY", "(Z)V", "enablePaste", "eLbhX59K", "", "id", "onTextContextMenuItem", "(I)Z", "ivfTYNl", "()V", "zDWsfFRp", "osx7Pl0E", "njNibPNp", "Z", "isCopyAllowed", "vo5p9AUA", "isPasteAllowed", "gmzPK", "Lcom/paytm/android/ebd/ui/EBDTextInputEditText$AAnYcst;", "mOnCutCopyPasteListener", "zYD7SXW6", "AAnYcst", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EBDTextInputEditText extends TextInputEditText {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AAnYcst mOnCutCopyPasteListener;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isCopyAllowed;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean isPasteAllowed;
    public static final int xINpNt2d = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void aXYSYCVY();

        void eLbhX59K();

        void eszJ2B0a();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EBDTextInputEditText(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void aXYSYCVY(boolean enableCopy) {
        this.isCopyAllowed = enableCopy;
    }

    public final void eLbhX59K(boolean enablePaste) {
        this.isPasteAllowed = enablePaste;
    }

    public final void ivfTYNl() {
        AAnYcst aAnYcst = this.mOnCutCopyPasteListener;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int id2) {
        switch (id2) {
            case R.id.cut:
                ivfTYNl();
                break;
            case R.id.copy:
                zDWsfFRp();
                break;
            case R.id.paste:
                osx7Pl0E();
                break;
        }
        boolean z10 = this.isCopyAllowed;
        if (!z10 && this.isPasteAllowed) {
            if (id2 != 16908341) {
                switch (id2) {
                }
            }
            return false;
        }
        boolean z11 = this.isPasteAllowed;
        if (!z11 && z10) {
            switch (id2) {
                case R.id.paste:
                case R.id.pasteAsPlainText:
                case R.id.replaceText:
                case R.id.autofill:
                    return false;
            }
        }
        if (!z11 && !z10) {
            switch (id2) {
                case R.id.selectAll:
                case R.id.cut:
                case R.id.copy:
                case R.id.paste:
                case R.id.pasteAsPlainText:
                case R.id.replaceText:
                case R.id.shareText:
                case R.id.autofill:
                    return false;
            }
        }
        return super.onTextContextMenuItem(id2);
    }

    public final void osx7Pl0E() {
        AAnYcst aAnYcst = this.mOnCutCopyPasteListener;
        if (aAnYcst != null) {
            aAnYcst.eLbhX59K();
        }
    }

    public final void setOnCutCopyPasteListener(AAnYcst listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mOnCutCopyPasteListener = listener;
    }

    public final void zDWsfFRp() {
        AAnYcst aAnYcst = this.mOnCutCopyPasteListener;
        if (aAnYcst != null) {
            aAnYcst.aXYSYCVY();
        }
    }

    public /* synthetic */ EBDTextInputEditText(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EBDTextInputEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isCopyAllowed = true;
        this.isPasteAllowed = true;
    }
}
