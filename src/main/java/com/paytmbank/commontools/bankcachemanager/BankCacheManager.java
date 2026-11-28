package com.paytmbank.commontools.bankcachemanager;

import Y7.HicDZW;
import Y7.IvVqPzQ;
import Y7.PNhZ1c;
import Y7.VaiTyLF;
import Y7.W7Cnq5;
import android.content.Context;
import com.paytmbank.commontools.appmanager.BankAppManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0002\u0010\u000bJ`\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0002\u0010\u0013J\u0012\u0010\u0014\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u0016\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0006H\u0086@¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0018\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/paytmbank/commontools/bankcachemanager/BankCacheManager;", "", "<init>", "()V", "getResponseFromCache", "Lkotlin/Pair;", "", "context", "Landroid/content/Context;", "url", "cacheKey", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addOrUpdateAResponseToCache", "", "response", SFMiYa.AUTOMATIC_INTERVAL, "", "vertical", "userMobile", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkForCacheSize", "deleteVerticalCache", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteACache", "userLogout", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commontools_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankCacheManager {
    public static final BankCacheManager INSTANCE = new BankCacheManager();

    private BankCacheManager() {
    }

    public static /* synthetic */ Object addOrUpdateAResponseToCache$default(BankCacheManager bankCacheManager, Context context, String str, String str2, String str3, Integer num, String str4, String str5, Continuation continuation, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 64) != 0) {
            str5 = null;
        }
        return bankCacheManager.addOrUpdateAResponseToCache(context, str, str2, str3, num, str4, str5, continuation);
    }

    private final boolean checkForCacheSize(Context context) {
        try {
            return HicDZW.eszJ2B0a.eszJ2B0a(context) < ((long) BankAppManager.INSTANCE.aXYSYCVY().getInteger("bankCacheMaxDBSize", 25));
        } catch (Exception unused) {
            return true;
        }
    }

    public static /* synthetic */ Object getResponseFromCache$default(BankCacheManager bankCacheManager, Context context, String str, String str2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        return bankCacheManager.getResponseFromCache(context, str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:47:0x0152  */
    /* JADX WARN: Code duplicated, block: B:49:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0157  */
    /* JADX WARN: Code duplicated, block: B:52:0x015d  */
    /* JADX WARN: Code duplicated, block: B:55:0x017b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0183  */
    /* JADX WARN: Code duplicated, block: B:60:0x0189  */
    /* JADX WARN: Code duplicated, block: B:62:0x0192  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x01be  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x013f, code lost:
    
        if (r3 == r4) goto L64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object addOrUpdateAResponseToCache(android.content.Context r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.Integer r25, java.lang.String r26, java.lang.String r27, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.Boolean, java.lang.String>> r28) {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.commontools.bankcachemanager.BankCacheManager.addOrUpdateAResponseToCache(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object deleteACache(String str, Continuation<? super Boolean> continuation) {
        PNhZ1c pNhZ1c;
        boolean zBooleanValue;
        if (continuation instanceof PNhZ1c) {
            pNhZ1c = (PNhZ1c) continuation;
            int i10 = pNhZ1c.f548c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pNhZ1c.f548c = i10 - Integer.MIN_VALUE;
            } else {
                pNhZ1c = new PNhZ1c(this, continuation);
            }
        } else {
            pNhZ1c = new PNhZ1c(this, continuation);
        }
        Object objELbhX59K = pNhZ1c.f546a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = pNhZ1c.f548c;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objELbhX59K);
            W7Cnq5 w7Cnq5EszJ2B0a = IvVqPzQ.eszJ2B0a();
            if (w7Cnq5EszJ2B0a != null) {
                pNhZ1c.f548c = 1;
                objELbhX59K = w7Cnq5EszJ2B0a.eLbhX59K(str, pNhZ1c);
                if (objELbhX59K == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                zBooleanValue = false;
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objELbhX59K);
        zBooleanValue = ((Boolean) objELbhX59K).booleanValue();
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object deleteVerticalCache(String str, Continuation<? super Boolean> continuation) {
        VaiTyLF vaiTyLF;
        boolean zBooleanValue;
        if (continuation instanceof VaiTyLF) {
            vaiTyLF = (VaiTyLF) continuation;
            int i10 = vaiTyLF.f571c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                vaiTyLF.f571c = i10 - Integer.MIN_VALUE;
            } else {
                vaiTyLF = new VaiTyLF(this, continuation);
            }
        } else {
            vaiTyLF = new VaiTyLF(this, continuation);
        }
        Object objOsx7Pl0E = vaiTyLF.f569a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = vaiTyLF.f571c;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objOsx7Pl0E);
            W7Cnq5 w7Cnq5EszJ2B0a = IvVqPzQ.eszJ2B0a();
            if (w7Cnq5EszJ2B0a != null) {
                vaiTyLF.f571c = 1;
                objOsx7Pl0E = w7Cnq5EszJ2B0a.osx7Pl0E(str, vaiTyLF);
                if (objOsx7Pl0E == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                zBooleanValue = false;
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objOsx7Pl0E);
        zBooleanValue = ((Boolean) objOsx7Pl0E).booleanValue();
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (r11 == r0) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getResponseFromCache(android.content.Context r8, java.lang.String r9, java.lang.String r10, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.String, java.lang.String>> r11) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.commontools.bankcachemanager.BankCacheManager.getResponseFromCache(android.content.Context, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object userLogout(Continuation<? super Unit> continuation) {
        W7Cnq5 w7Cnq5EszJ2B0a = IvVqPzQ.eszJ2B0a();
        if (w7Cnq5EszJ2B0a == null) {
            return Unit.INSTANCE;
        }
        Object objZDWsfFRp = w7Cnq5EszJ2B0a.zDWsfFRp(continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }
}
