package net.one97.paytm.recharge.common.utils;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ZnYtB8l {
    public volatile Object aXYSYCVY;
    public Function1 eszJ2B0a;

    public ZnYtB8l(Function1 creator) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.eszJ2B0a = creator;
    }

    public final Object eszJ2B0a(Object obj) {
        Object objInvoke;
        Object obj2 = this.aXYSYCVY;
        if (obj2 != null) {
            return obj2;
        }
        synchronized (this) {
            objInvoke = this.aXYSYCVY;
            if (objInvoke == null) {
                Function1 function1 = this.eszJ2B0a;
                Intrinsics.checkNotNull(function1);
                objInvoke = function1.invoke(obj);
                this.aXYSYCVY = objInvoke;
                this.eszJ2B0a = null;
            }
        }
        return objInvoke;
    }
}
