package com.paytm.android.chat.usecase.groups;

import com.paytm.android.chat.bean.ChannelMetaData;
import com.paytm.android.chat.bean.NamingBehaviour;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Lx1jI implements JQAVH {
    public final com.paytm.android.chat.AAnYcst aXYSYCVY;
    public final com.paytm.android.chat.data.MY3jR eLbhX59K;
    public final com.paytm.android.chat.usecase.LNd998w eszJ2B0a;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.this.eszJ2B0a(null, this);
        }
    }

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
            return Lx1jI.this.eLbhX59K(null, this);
        }
    }

    public Lx1jI(com.paytm.android.chat.usecase.LNd998w groupOperationsUseCase, com.paytm.android.chat.AAnYcst communicator, com.paytm.android.chat.data.MY3jR configStore, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs) {
        Intrinsics.checkNotNullParameter(groupOperationsUseCase, "groupOperationsUseCase");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        this.eszJ2B0a = groupOperationsUseCase;
        this.aXYSYCVY = communicator;
        this.eLbhX59K = configStore;
        this.zDWsfFRp = sharedPrefs;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object eLbhX59K(p672w2.U080F u080f, Continuation continuation) throws JSONException, UnsupportedEncodingException {
        MY3jR mY3jR;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        MY3jR mY3jR2 = mY3jR;
        Object objFIz14cTt = mY3jR2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objFIz14cTt);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("featuretype", "invite_via_link");
            StringBuilder sb2 = new StringBuilder("paytmmp://chat?featuretype=invite_via_link&");
            jSONObject.put(p524r4.HicDZW.KEY_CHANNEL_URL, u080f.myMyVU());
            sb2.append("groupChannelUrl=" + u080f.myMyVU() + "&");
            Long lYdGaB1bU = u080f.ydGaB1bU();
            if (lYdGaB1bU != null) {
                String strDUI84 = com.paytm.android.chat.utils.NUIvmoc.dUI84(lYdGaB1bU.longValue(), "dd MMM yyyy");
                jSONObject.put("channelCreatedAt", strDUI84);
                Intrinsics.checkNotNull(strDUI84);
                sb2.append("channelCreatedAt=" + VVpVRy.eszJ2B0a(strDUI84) + "&");
            }
            jSONObject.put("source", "chatProfile");
            sb2.append("source=chatProfile&");
            jSONObject.put("channelProfileUrl", u080f.e13FQ6());
            ChannelMetaData channelMetaDataPXVfQS = u080f.pXVfQS();
            NamingBehaviour namingBehaviour = channelMetaDataPXVfQS != null ? channelMetaDataPXVfQS.getNamingBehaviour() : null;
            NamingBehaviour namingBehaviour2 = NamingBehaviour.TEMPLATE;
            if (namingBehaviour != namingBehaviour2) {
                jSONObject.put("name", u080f.aB0u11());
                sb2.append("name=" + VVpVRy.eszJ2B0a(u080f.aB0u11()) + "&");
            }
            ChannelMetaData channelMetaDataPXVfQS2 = u080f.pXVfQS();
            if ((channelMetaDataPXVfQS2 != null ? channelMetaDataPXVfQS2.getNamingBehaviour() : null) == namingBehaviour2) {
                jSONObject.put("templatizedName", u080f.zlPyDfl());
                sb2.append("templatizedName=" + VVpVRy.eszJ2B0a(u080f.zlPyDfl()) + "&");
                List listZDWsfFRp = com.paytm.android.chat.utils.GU39Hcg.zDWsfFRp(u080f.zlPyDfl(), null, 2, null);
                ArrayList<String> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZDWsfFRp, 10));
                Iterator it2 = listZDWsfFRp.iterator();
                while (it2.hasNext()) {
                    arrayList.add((String) ((Pair) it2.next()).getSecond());
                }
                for (String str : arrayList) {
                    com.paytm.android.chat.utils.GU39Hcg gU39Hcg = com.paytm.android.chat.utils.GU39Hcg.eszJ2B0a;
                    G2.VI3TfJlk vI3TfJlkEszJ2B0a = u080f.oG3PNj().eszJ2B0a(str);
                    String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(gU39Hcg.dUI84(vI3TfJlkEszJ2B0a != null ? vI3TfJlkEszJ2B0a.iQPti() : null));
                    if (strGA0EO == null) {
                        if (Intrinsics.areEqual(this.zDWsfFRp.getUserId(), str)) {
                            G2.VI3TfJlk vI3TfJlkKOOHmYh = u080f.kOOHmYh();
                            strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(gU39Hcg.dUI84(vI3TfJlkKOOHmYh != null ? vI3TfJlkKOOHmYh.iQPti() : null));
                            if (strGA0EO == null) {
                                strGA0EO = "Member";
                            }
                        } else {
                            strGA0EO = "Member";
                        }
                    }
                    jSONObject.put(str, strGA0EO);
                    sb2.append(str + p497q7.SFMiYa.EQUAL_TO + strGA0EO + "&");
                }
            }
            sb2.append("channelProfileUrl=" + u080f.e13FQ6());
            HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("af_scheme", "paytmmp://chat"), TuplesKt.to("af_dp", sb2.toString()), TuplesKt.to("af_scheme_parameter", jSONObject.toString()));
            com.paytm.android.chat.AAnYcst aAnYcst = this.aXYSYCVY;
            String strMyMyVU = u080f.myMyVU();
            mY3jR2.L$0 = u080f;
            mY3jR2.label = 1;
            objFIz14cTt = aAnYcst.fIz14cTt(strMyMyVU, mapHashMapOf, mY3jR2);
            if (objFIz14cTt != coroutine_suspended) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = (String) mY3jR2.L$0;
            ResultKt.throwOnFailure(objFIz14cTt);
            return str2;
        }
        u080f = (p672w2.U080F) mY3jR2.L$0;
        ResultKt.throwOnFailure(objFIz14cTt);
        String str3 = (String) objFIz14cTt;
        com.paytm.android.chat.usecase.LNd998w lNd998w = this.eszJ2B0a;
        com.paytm.android.chat.usecase.MY3jR mY3jR3 = com.paytm.android.chat.usecase.MY3jR.UPDATE_INVITE_URL;
        String strMyMyVU2 = u080f.myMyVU();
        mY3jR2.L$0 = str3;
        mY3jR2.label = 2;
        return com.paytm.android.chat.usecase.LNd998w.MY3jR.eszJ2B0a(lNd998w, mY3jR3, strMyMyVU2, "ChatProfile", null, str3, null, null, mY3jR2, 104, null) == coroutine_suspended ? coroutine_suspended : str3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.android.chat.usecase.groups.JQAVH
    public Object eszJ2B0a(p672w2.U080F u080f, Continuation continuation) throws JSONException, UnsupportedEncodingException {
        AAnYcst aAnYcst;
        String str;
        String str2;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 != 0) {
            if (i11 == 1) {
                str2 = (String) aAnYcst.L$0;
                ResultKt.throwOnFailure(obj);
                return new NUIvmoc((String) obj, str2);
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) aAnYcst.L$0;
            ResultKt.throwOnFailure(obj);
            return new NUIvmoc((String) obj, str);
        }
        ResultKt.throwOnFailure(obj);
        if (u080f == null) {
            return null;
        }
        ChannelMetaData channelMetaDataPXVfQS = u080f.pXVfQS();
        String inviteSmartLink = channelMetaDataPXVfQS != null ? channelMetaDataPXVfQS.getInviteSmartLink() : null;
        ChannelMetaData channelMetaDataPXVfQS2 = u080f.pXVfQS();
        Long inviteSmartLinkCreatedAt = channelMetaDataPXVfQS2 != null ? channelMetaDataPXVfQS2.getInviteSmartLinkCreatedAt() : null;
        ChannelMetaData channelMetaDataPXVfQS3 = u080f.pXVfQS();
        String strAB0u11 = (channelMetaDataPXVfQS3 != null ? channelMetaDataPXVfQS3.getNamingBehaviour() : null) != NamingBehaviour.TEMPLATE ? u080f.aB0u11() : "";
        if (inviteSmartLink == null || StringsKt.isBlank(inviteSmartLink) || inviteSmartLinkCreatedAt == null) {
            aAnYcst.L$0 = strAB0u11;
            aAnYcst.label = 2;
            Object objELbhX59K = eLbhX59K(u080f, aAnYcst);
            if (objELbhX59K != coroutine_suspended) {
                String str3 = strAB0u11;
                obj = objELbhX59K;
                str = str3;
                return new NUIvmoc((String) obj, str);
            }
        } else {
            if (com.paytm.android.chat.utils.SFMiYa.eszJ2B0a() - inviteSmartLinkCreatedAt.longValue() <= TimeUnit.DAYS.toMillis(this.eLbhX59K.sgCXktTD())) {
                return new NUIvmoc(inviteSmartLink, strAB0u11);
            }
            aAnYcst.L$0 = strAB0u11;
            aAnYcst.label = 1;
            Object objELbhX59K2 = eLbhX59K(u080f, aAnYcst);
            if (objELbhX59K2 != coroutine_suspended) {
                String str4 = strAB0u11;
                obj = objELbhX59K2;
                str2 = str4;
                return new NUIvmoc((String) obj, str2);
            }
        }
        return coroutine_suspended;
    }
}
