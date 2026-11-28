package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XR9Xco extends AXWzg4r {
    public final Handler gmzPK;
    public final Activity njNibPNp;
    public final Context vo5p9AUA;
    public final FragmentManager xINpNt2d;
    public final int zYD7SXW6;

    public XR9Xco(Activity activity, Context context, Handler handler, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.njNibPNp = activity;
        this.vo5p9AUA = context;
        this.gmzPK = handler;
        this.zYD7SXW6 = i10;
        this.xINpNt2d = new EY5bX();
    }

    public final FragmentManager dUI84() {
        return this.xINpNt2d;
    }

    public final Activity ivfTYNl() {
        return this.njNibPNp;
    }

    public abstract void mTWLV();

    public final Handler oZ7qYn() {
        return this.gmzPK;
    }

    public final Context osx7Pl0E() {
        return this.vo5p9AUA;
    }

    public void q1ORKN(Fragment fragment, String[] permissions, int i10) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
    }

    public abstract LayoutInflater qLLw0g();

    public abstract void rjljd6i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract boolean uTIfLNK0(String str);

    public void uYRSwDm(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (i10 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        fc6oya3h.RFQ3AA8.rJCQt16(this.vo5p9AUA, intent, bundle);
    }

    public void yxejkub(Fragment fragment, IntentSender intent, int i10, Intent intent2, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (i10 != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        Activity activity = this.njNibPNp;
        if (activity == null) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        ypmo8tp.AAnYcst.wtGiK9b(activity, intent, i10, intent2, i11, i12, i13, bundle);
    }

    public abstract Object zPJpxWz();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XR9Xco(FragmentActivity activity) {
        this(activity, activity, new Handler(), 0);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
