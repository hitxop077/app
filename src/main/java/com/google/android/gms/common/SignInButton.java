package com.google.android.gms.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zaaa;
import f5zilcb.O0DWnU;
import i19vi2zz.N1vNRFSd;
import tsx2poc.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SignInButton extends FrameLayout implements View.OnClickListener {
    public View gmzPK;
    public int njNibPNp;
    public int vo5p9AUA;
    public View.OnClickListener zYD7SXW6;

    public SignInButton(Context context) {
        this(context, null);
    }

    public final void eszJ2B0a(Context context) {
        View view = this.gmzPK;
        if (view != null) {
            removeView(view);
        }
        try {
            this.gmzPK = O0DWnU.eLbhX59K(context, this.njNibPNp, this.vo5p9AUA);
        } catch (N1vNRFSd.MY3jR unused) {
            int i10 = this.njNibPNp;
            int i11 = this.vo5p9AUA;
            zaaa zaaaVar = new zaaa(context, null);
            zaaaVar.eszJ2B0a(context.getResources(), i10, i11);
            this.gmzPK = zaaaVar;
        }
        addView(this.gmzPK);
        this.gmzPK.setEnabled(isEnabled());
        this.gmzPK.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.zYD7SXW6;
        if (onClickListener == null || view != this.gmzPK) {
            return;
        }
        onClickListener.onClick(this);
    }

    public void setColorScheme(int i10) {
        setStyle(this.njNibPNp, i10);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.gmzPK.setEnabled(z10);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.zYD7SXW6 = onClickListener;
        View view = this.gmzPK;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    @Deprecated
    public void setScopes(Scope[] scopeArr) {
        setStyle(this.njNibPNp, this.vo5p9AUA);
    }

    public void setSize(int i10) {
        setStyle(i10, this.vo5p9AUA);
    }

    public void setStyle(int i10, int i11) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        eszJ2B0a(getContext());
    }

    public SignInButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Deprecated
    public void setStyle(int i10, int i11, Scope[] scopeArr) {
        setStyle(i10, i11);
    }

    public SignInButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.zYD7SXW6 = null;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, LNd998w.SignInButton, 0, 0);
        try {
            this.njNibPNp = typedArrayObtainStyledAttributes.getInt(LNd998w.SignInButton_buttonSize, 0);
            this.vo5p9AUA = typedArrayObtainStyledAttributes.getInt(LNd998w.SignInButton_colorScheme, 2);
            typedArrayObtainStyledAttributes.recycle();
            setStyle(this.njNibPNp, this.vo5p9AUA);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }
}
