package com.paytmbank.walletnew;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class NhWfWlu {
    public boolean aXYSYCVY;
    public int eLbhX59K;
    public Context eszJ2B0a;
    public int zDWsfFRp;

    public /* synthetic */ NhWfWlu(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public abstract RecyclerView.GU39Hcg aXYSYCVY(Ncz6mJ ncz6mJ, RecyclerView recyclerView);

    public abstract boolean bsO5Vo();

    public abstract void c1pvtY();

    public abstract androidx.lifecycle.ZKBAd eszJ2B0a(int i10);

    public abstract void ivfTYNl(int i10, Runnable runnable);

    public final Context jAM6dcNA() {
        return this.eszJ2B0a;
    }

    public abstract void mK94T();

    public abstract String[] mTWLV();

    public abstract int n84TFkA9();

    public abstract void osx7Pl0E(Context context, View view);

    public abstract String oyaOvpOs();

    public abstract void q1ORKN(Throwable th2);

    public abstract void qLLw0g(TextView textView);

    public abstract Pair rJCQt16();

    public abstract void rjljd6i(View view);

    public abstract Drawable rtsRj();

    public abstract void sMxPLer();

    public abstract androidx.lifecycle.ZKBAd uTIfLNK0();

    public final int uYRSwDm() {
        return this.zDWsfFRp;
    }

    public abstract Fragment yxejkub();

    public abstract void zPJpxWz(FrameLayout frameLayout);

    public NhWfWlu(Context context) {
        this.eszJ2B0a = context;
        sMxPLer();
        this.aXYSYCVY = true;
        this.eLbhX59K = KOcix7AQ.wallet_passbook_wallet;
        this.zDWsfFRp = KOcix7AQ.wallet_passbook_available_balance;
    }

    public void eImdmIyv() {
    }

    public void eLbhX59K() {
    }

    public void oZ7qYn(MenuItem menuItem) {
    }

    public void dUI84(Menu menu, MenuInflater menuInflater) {
    }

    public void zDWsfFRp(int i10, int i11, Intent intent) {
    }
}
