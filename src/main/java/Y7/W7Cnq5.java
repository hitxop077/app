package Y7;

import com.paytmbank.commontools.bankcachemanager.data.local.db.BankCacheManagerDatabase;
import com.paytmbank.commontools.bankcachemanager.data.model.entities.BankCacheDetailsEntity;
import java.util.List;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class W7Cnq5 {
    public static W7Cnq5 aXYSYCVY;
    public final BankCacheManagerDatabase eszJ2B0a;

    public W7Cnq5(BankCacheManagerDatabase bankCacheManagerDatabase) {
        Intrinsics.checkNotNullParameter(bankCacheManagerDatabase, "bankCacheManagerDatabase");
        this.eszJ2B0a = bankCacheManagerDatabase;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0068, code lost:
    
        if (r8 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object aXYSYCVY(java.lang.String r6, java.lang.String r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof Y7.LNd998w
            if (r0 == 0) goto L13
            r0 = r8
            Y7.LNd998w r0 = (Y7.LNd998w) r0
            int r1 = r0.f533c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f533c = r1
            goto L18
        L13:
            Y7.LNd998w r0 = new Y7.LNd998w
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f531a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f533c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L2c
            goto L6b
        L2c:
            r6 = move-exception
            goto L6e
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L2c
            goto L57
        L3a:
            kotlin.ResultKt.throwOnFailure(r8)
            if (r7 == 0) goto L5a
            int r8 = r7.length()     // Catch: java.lang.Exception -> L2c
            if (r8 != 0) goto L46
            goto L5a
        L46:
            com.paytmbank.commontools.bankcachemanager.data.local.db.BankCacheManagerDatabase r6 = r5.eszJ2B0a     // Catch: java.lang.Exception -> L2c
            Y7.CPitRVD r6 = r6.rJCQt16()     // Catch: java.lang.Exception -> L2c
            r0.f533c = r4     // Catch: java.lang.Exception -> L2c
            Y7.LzHtV r6 = (Y7.LzHtV) r6     // Catch: java.lang.Exception -> L2c
            java.lang.Object r8 = r6.ivfTYNl(r7, r0)     // Catch: java.lang.Exception -> L2c
            if (r8 != r1) goto L57
            goto L6a
        L57:
            com.paytmbank.commontools.bankcachemanager.data.model.entities.BankCacheDetailsEntity r8 = (com.paytmbank.commontools.bankcachemanager.data.model.entities.BankCacheDetailsEntity) r8     // Catch: java.lang.Exception -> L2c
            return r8
        L5a:
            com.paytmbank.commontools.bankcachemanager.data.local.db.BankCacheManagerDatabase r7 = r5.eszJ2B0a     // Catch: java.lang.Exception -> L2c
            Y7.CPitRVD r7 = r7.rJCQt16()     // Catch: java.lang.Exception -> L2c
            r0.f533c = r3     // Catch: java.lang.Exception -> L2c
            Y7.LzHtV r7 = (Y7.LzHtV) r7     // Catch: java.lang.Exception -> L2c
            java.lang.Object r8 = r7.qLLw0g(r6, r0)     // Catch: java.lang.Exception -> L2c
            if (r8 != r1) goto L6b
        L6a:
            return r1
        L6b:
            com.paytmbank.commontools.bankcachemanager.data.model.entities.BankCacheDetailsEntity r8 = (com.paytmbank.commontools.bankcachemanager.data.model.entities.BankCacheDetailsEntity) r8     // Catch: java.lang.Exception -> L2c
            return r8
        L6e:
            Y7.HicDZW r7 = Y7.HicDZW.eszJ2B0a
            java.lang.String r6 = r6.getMessage()
            if (r6 != 0) goto L78
            java.lang.String r6 = "Exception in getACacheDetails/getACacheDetailsThroughUrl"
        L78:
            r8 = 8
            Y7.HicDZW.aXYSYCVY(r7, r6, r8)
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Y7.W7Cnq5.aXYSYCVY(java.lang.String, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(String str, ContinuationImpl continuationImpl) {
        MY3jR mY3jR;
        if (continuationImpl instanceof MY3jR) {
            mY3jR = (MY3jR) continuationImpl;
            int i10 = mY3jR.f537c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.f537c = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(this, continuationImpl);
            }
        } else {
            mY3jR = new MY3jR(this, continuationImpl);
        }
        Object obj = mY3jR.f535a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.f537c;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                CPitRVD cPitRVDRJCQt16 = this.eszJ2B0a.rJCQt16();
                mY3jR.f537c = 1;
                if (((LzHtV) cPitRVDRJCQt16).eLbhX59K(str, mY3jR) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(true);
        } catch (Exception e10) {
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            String message = e10.getMessage();
            if (message == null) {
                message = "Exception in clearAResponseFromCache";
            }
            HicDZW.aXYSYCVY(hicDZW, message, 8);
            return Boxing.boxBoolean(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object eszJ2B0a(String str, String str2, String str3, long j10, String str4, String str5, ContinuationImpl continuationImpl) {
        N1vNRFSd n1vNRFSd;
        if (continuationImpl instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuationImpl;
            int i10 = n1vNRFSd.f540c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.f540c = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(this, continuationImpl);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(this, continuationImpl);
        }
        Object obj = n1vNRFSd.f538a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.f540c;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                BankCacheDetailsEntity bankCacheDetailsEntity = new BankCacheDetailsEntity(str2 == null ? str : str2, str, str3, Boxing.boxLong(j10), System.currentTimeMillis(), str4, str5);
                CPitRVD cPitRVDRJCQt16 = this.eszJ2B0a.rJCQt16();
                List listListOf = CollectionsKt.listOf(bankCacheDetailsEntity);
                n1vNRFSd.f540c = 1;
                if (((LzHtV) cPitRVDRJCQt16).osx7Pl0E(listListOf, n1vNRFSd) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(true);
        } catch (Exception e10) {
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            String message = e10.getMessage();
            if (message == null) {
                message = "Exception in insertAllCacheEntity";
            }
            HicDZW.aXYSYCVY(hicDZW, message, 8);
            return Boxing.boxBoolean(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object ivfTYNl(String str, String str2, String str3, long j10, String str4, String str5, ContinuationImpl continuationImpl) {
        XbU7b xbU7b;
        if (continuationImpl instanceof XbU7b) {
            xbU7b = (XbU7b) continuationImpl;
            int i10 = xbU7b.f574c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xbU7b.f574c = i10 - Integer.MIN_VALUE;
            } else {
                xbU7b = new XbU7b(this, continuationImpl);
            }
        } else {
            xbU7b = new XbU7b(this, continuationImpl);
        }
        Object obj = xbU7b.f572a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xbU7b.f574c;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                BankCacheDetailsEntity bankCacheDetailsEntity = new BankCacheDetailsEntity(str2 == null ? str : str2, str, str3, Boxing.boxLong(j10), System.currentTimeMillis(), str4, str5);
                CPitRVD cPitRVDRJCQt16 = this.eszJ2B0a.rJCQt16();
                xbU7b.f574c = 1;
                if (((LzHtV) cPitRVDRJCQt16).aXYSYCVY(bankCacheDetailsEntity, xbU7b) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(true);
        } catch (Exception e10) {
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            String message = e10.getMessage();
            if (message == null) {
                message = "Exception in updateACacheDetails";
            }
            HicDZW.aXYSYCVY(hicDZW, message, 8);
            return Boxing.boxBoolean(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object osx7Pl0E(String str, ContinuationImpl continuationImpl) {
        RFQ3AA8 rfq3aa8;
        if (continuationImpl instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuationImpl;
            int i10 = rfq3aa8.f554c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.f554c = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(this, continuationImpl);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(this, continuationImpl);
        }
        Object obj = rfq3aa8.f552a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.f554c;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                CPitRVD cPitRVDRJCQt16 = this.eszJ2B0a.rJCQt16();
                rfq3aa8.f554c = 1;
                if (((LzHtV) cPitRVDRJCQt16).zDWsfFRp(str, rfq3aa8) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(true);
        } catch (Exception e10) {
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            String message = e10.getMessage();
            if (message == null) {
                message = "Exception in clearVerticalCache";
            }
            HicDZW.aXYSYCVY(hicDZW, message, 8);
            return Boxing.boxBoolean(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zDWsfFRp(Continuation continuation) {
        AAnYcst aAnYcst;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.f479c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.f479c = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(this, continuation);
            }
        } else {
            aAnYcst = new AAnYcst(this, continuation);
        }
        Object obj = aAnYcst.f477a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.f479c;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                CPitRVD cPitRVDRJCQt16 = this.eszJ2B0a.rJCQt16();
                aAnYcst.f479c = 1;
                if (((LzHtV) cPitRVDRJCQt16).eszJ2B0a(aAnYcst) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(true);
        } catch (Exception e10) {
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            String message = e10.getMessage();
            if (message == null) {
                message = "Exception in clearCacheDetails";
            }
            HicDZW.aXYSYCVY(hicDZW, message, 8);
            return Boxing.boxBoolean(false);
        }
    }
}
