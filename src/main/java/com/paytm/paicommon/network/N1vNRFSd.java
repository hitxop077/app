package com.paytm.paicommon.network;

import android.content.Context;
import com.paytm.paicommon.HicDZW;
import java.net.URL;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import p282j6.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.aXYSYCVY(null, null, 0, null, false, false, false, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.paytm.paicommon.network.LNd998w
    public Object aXYSYCVY(p466p6.RFQ3AA8 rfq3aa8, List list, int i10, p6.LNd998w.MY3jR mY3jR, boolean z10, boolean z11, boolean z12, Continuation continuation) throws Exception {
        MY3jR mY3jR2;
        Context contextSVizei;
        String serverEndPoints;
        String strValueOf;
        String bankPushEndPoint;
        String bankSignalEndpoint;
        int i11;
        p6.LNd998w.MY3jR mY3jR3 = mY3jR;
        if (continuation instanceof MY3jR) {
            MY3jR mY3jR4 = (MY3jR) continuation;
            int i12 = mY3jR4.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                mY3jR4.label = i12 - Integer.MIN_VALUE;
                mY3jR2 = mY3jR4;
            } else {
                mY3jR2 = new MY3jR(continuation);
            }
        } else {
            mY3jR2 = new MY3jR(continuation);
        }
        Object obj = mY3jR2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i13 = mY3jR2.label;
        if (i13 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                Bv3FS bv3FS = Bv3FS.eszJ2B0a;
                HicDZW hicDZWOsx7Pl0E = bv3FS.osx7Pl0E(mY3jR3);
                String strZDWsfFRp = p436o6.MY3jR.eszJ2B0a.zDWsfFRp(list, rfq3aa8, i10, mY3jR3);
                try {
                    if (strZDWsfFRp == null || strZDWsfFRp.length() == 0) {
                        throw new p344l6.MY3jR("request body is empty");
                    }
                    String string = "/v2/api/signals/batch";
                    String secretRequesterID = rfq3aa8.getSecretRequesterID();
                    if (secretRequesterID == null) {
                        try {
                            secretRequesterID = rfq3aa8.getClientName();
                        } catch (Exception e10) {
                            e = e10;
                        }
                    }
                    if (secretRequesterID == null || secretRequesterID.length() == 0) {
                        throw new p344l6.MY3jR("config.clientName is null");
                    }
                    String str = rfq3aa8.getQ7.SFMiYa.KEY_SECRET java.lang.String();
                    if (str == null || str.length() == 0) {
                        throw new p344l6.MY3jR("config.secret is null");
                    }
                    String serverEndPoints2 = rfq3aa8.getServerEndPoints();
                    if (serverEndPoints2 == null || serverEndPoints2.length() == 0) {
                        throw new p344l6.MY3jR("config.serverEndPoints is null");
                    }
                    if (hicDZWOsx7Pl0E == null || (contextSVizei = hicDZWOsx7Pl0E.sVizei()) == null || (serverEndPoints = rfq3aa8.getServerEndPoints()) == null || (strValueOf = rfq3aa8.getQ7.SFMiYa.KEY_SECRET java.lang.String()) == null) {
                        return null;
                    }
                    p6.LNd998w.MY3jR mY3jR5 = p6.LNd998w.MY3jR.SIGNAL;
                    boolean z13 = false;
                    try {
                        bv3FS.zDWsfFRp(mY3jR5).oZ7qYn("isBankEnabled - >>>>>>" + z11 + ">>bankSignalOnSf" + rfq3aa8.getBankSignalOnSf() + ">>!config?.bankSignalEndpoint" + rfq3aa8.getBankSignalEndpoint(), new Object[0]);
                        if (z11 && (bankSignalEndpoint = rfq3aa8.getBankSignalEndpoint()) != null && bankSignalEndpoint.length() != 0) {
                            serverEndPoints = String.valueOf(rfq3aa8.getBankSignalEndpoint());
                            String path = new URL(serverEndPoints).getPath();
                            bv3FS.zDWsfFRp(mY3jR5).oZ7qYn("bankurl - >>>>>>" + path, new Object[0]);
                            if (path != null && path.length() != 0) {
                                string = path.toString();
                            }
                            strValueOf = String.valueOf(rfq3aa8.getBankSignalSecret());
                            bv3FS.zDWsfFRp(mY3jR5).oZ7qYn("bank apiUrl - >>>>>>" + string, new Object[0]);
                        }
                        try {
                            bv3FS.zDWsfFRp(mY3jR5).oZ7qYn("isBankPushEnable - >>>>>>" + z12 + ">>config.isBankPushEnabled" + rfq3aa8.getIsBankPushEnabled() + ">>config.bankPushEndPoint" + rfq3aa8.getBankPushEndPoint(), new Object[0]);
                            if (Intrinsics.areEqual(rfq3aa8.getIsBankPushEnabled(), Boxing.boxBoolean(true)) && z12 && (bankPushEndPoint = rfq3aa8.getBankPushEndPoint()) != null && bankPushEndPoint.length() != 0) {
                                serverEndPoints = String.valueOf(rfq3aa8.getBankPushEndPoint());
                                String path2 = new URL(serverEndPoints).getPath();
                                bv3FS.zDWsfFRp(mY3jR5).oZ7qYn("bankPushUrl - >>>>>>" + path2, new Object[0]);
                                if (path2 != null && path2.length() != 0) {
                                    string = path2.toString();
                                }
                                strValueOf = String.valueOf(rfq3aa8.getBankPushSecret());
                                bv3FS.zDWsfFRp(mY3jR5).oZ7qYn("bankPushUrl apiUrl - >>>>>>" + string, new Object[0]);
                            }
                            String str2 = string;
                            String str3 = strValueOf;
                            z13 = false;
                            bv3FS.zDWsfFRp(mY3jR5).oZ7qYn(" secret - >>>>>>" + str3 + ">>clientName" + secretRequesterID + ">>serverEndPointFull" + rfq3aa8.getServerEndPointFull(), new Object[0]);
                            com.paytm.paicommon.network.MY3jR mY3jR6 = com.paytm.paicommon.network.MY3jR.eszJ2B0a;
                            String serverEndPointFull = rfq3aa8.getServerEndPointFull();
                            mY3jR2.L$0 = mY3jR3;
                            mY3jR2.label = 1;
                            Object objZDWsfFRp = mY3jR6.zDWsfFRp(contextSVizei, strZDWsfFRp, str2, "POST", serverEndPoints, str3, secretRequesterID, true, String.class, mY3jR3, z10, z11, z12, serverEndPointFull, mY3jR2);
                            return objZDWsfFRp == coroutine_suspended ? coroutine_suspended : objZDWsfFRp;
                        } catch (Exception e11) {
                            e = e11;
                            mY3jR2 = 0;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        mY3jR2 = z13;
                    }
                } catch (Exception e13) {
                    e = e13;
                }
            } catch (Exception e14) {
                e = e14;
                mY3jR2 = 0;
            }
            mY3jR3 = mY3jR;
            i11 = mY3jR2;
            Bv3FS.eszJ2B0a.zDWsfFRp(mY3jR3).uYRSwDm(e, "(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR3) + ")[pai_network Exception]", new Object[i11]);
            throw e;
        }
        if (i13 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p6.LNd998w.MY3jR mY3jR7 = (p6.LNd998w.MY3jR) mY3jR2.L$0;
        try {
            ResultKt.throwOnFailure(obj);
            return obj;
        } catch (Exception e15) {
            e = e15;
            mY3jR3 = mY3jR7;
        }
        i11 = 0;
        Bv3FS.eszJ2B0a.zDWsfFRp(mY3jR3).uYRSwDm(e, "(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR3) + ")[pai_network Exception]", new Object[i11]);
        throw e;
    }

    @Override // com.paytm.paicommon.network.LNd998w
    public void eszJ2B0a(p6.LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
    }
}
