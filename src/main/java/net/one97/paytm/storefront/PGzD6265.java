package net.one97.paytm.storefront;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.bridgeHandlers.BridgeHandlerUtils;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import net.one97.storefront.client.SFCacheDataType;
import net.one97.storefront.client.SFVerticalCacheData;
import net.one97.storefront.utils.SFCacheUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class PGzD6265 {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;
    public final Fi.RFQ3AA8 aXYSYCVY;
    public final H5Event eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ int $cacheOperation;
        final /* synthetic */ String $items;
        final /* synthetic */ JSONObject $metaData;
        int label;
        final /* synthetic */ PGzD6265 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, int i10, PGzD6265 pGzD6265, JSONObject jSONObject, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$items = str;
            this.$cacheOperation = i10;
            this.this$0 = pGzD6265;
            this.$metaData = jSONObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$items, this.$cacheOperation, this.this$0, this.$metaData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            AAnYcst aAnYcst;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
                CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
                String str = this.$items;
                int i11 = this.$cacheOperation;
                this.label = 1;
                aAnYcst = this;
                if (SFCacheUtils.Companion.updateProgressItemsFromH5$default(companion, cJRJarvisApplicationAXYSYCVY, str, i11, false, aAnYcst, 8, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                aAnYcst = this;
            }
            PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(aAnYcst.this$0.eszJ2B0a, aAnYcst.$metaData, aAnYcst.this$0.aXYSYCVY);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final void dUI84() {
        JSONObject params = this.eszJ2B0a.getParams();
        JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("data") : null;
        if (BridgeHandlerUtils.eszJ2B0a.rjljd6i(jSONObjectOptJSONObject)) {
            oZ7qYn("data must not be empty", Fi.AAnYcst.INVALID_PARAM);
        } else {
            osx7Pl0E(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("key") : null, jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optBoolean("fire_event_flux") : false);
        }
    }

    public final void eLbhX59K(String str) throws JSONException {
        Object verticalData = SFCacheUtils.INSTANCE.getVerticalData(str);
        Objects.toString(verticalData);
        if (verticalData == null) {
            oZ7qYn("Unable to find items with key " + str, Fi.AAnYcst.NOT_FOUND);
            return;
        }
        try {
            JSONObject jSONObjectPut = new JSONObject().put("key", verticalData);
            PaytmPhoenixCommonUtil.Companion companion = PaytmPhoenixCommonUtil.eszJ2B0a;
            H5Event h5Event = this.eszJ2B0a;
            Intrinsics.checkNotNull(jSONObjectPut);
            companion.eTQUrp(h5Event, jSONObjectPut, this.aXYSYCVY);
        } catch (Exception e10) {
            e10.toString();
            oZ7qYn("Error in parsing data", Fi.AAnYcst.UNKNOWN_ERROR);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final SFCacheDataType ivfTYNl(Object obj, String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Type is mandatory");
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -891985903:
                    if (str.equals("string")) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                        return new SFCacheDataType.StringTypeSF((String) obj);
                    }
                    break;
                case 104431:
                    if (str.equals("int")) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                        return new SFCacheDataType.IntTypeSF(((Integer) obj).intValue());
                    }
                    break;
                case 3029738:
                    if (str.equals("bool")) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                        return new SFCacheDataType.BooleanTypeSF(((Boolean) obj).booleanValue());
                    }
                    break;
                case 97526364:
                    if (str.equals("float")) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                        return new SFCacheDataType.FloatTypeSF(((Float) obj).floatValue());
                    }
                    break;
            }
        }
        throw new IllegalArgumentException("Invalid type " + str);
    }

    public final void oZ7qYn(String str, Fi.AAnYcst aAnYcst) throws JSONException {
        PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(this.eszJ2B0a, aAnYcst, str, this.aXYSYCVY);
    }

    public final void osx7Pl0E(JSONArray jSONArray, boolean z10) throws JSONException {
        ArrayList<String> arrayList;
        Objects.toString(jSONArray);
        if (jSONArray != null) {
            try {
                int length = jSONArray.length();
                arrayList = new ArrayList(length);
                for (int i10 = 0; i10 < length; i10++) {
                    arrayList.add(jSONArray.optString(i10));
                }
            } catch (Exception e10) {
                e10.toString();
                oZ7qYn("Error in parsing data", Fi.AAnYcst.UNKNOWN_ERROR);
                return;
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            String str = null;
            for (String str2 : arrayList) {
                SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
                Intrinsics.checkNotNull(str2);
                Object verticalData = companion.getVerticalData(str2);
                str = ((Object) str) + (verticalData != null ? verticalData.toString() : null);
            }
        }
        if (arrayList != null) {
            SFCacheUtils.INSTANCE.removeVerticalData(arrayList, z10);
        }
        PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(this.eszJ2B0a, new JSONObject(), this.aXYSYCVY);
    }

    public final void qLLw0g() {
        String lowerCase;
        JSONObject params = this.eszJ2B0a.getParams();
        JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("data") : null;
        if (BridgeHandlerUtils.eszJ2B0a.rjljd6i(jSONObjectOptJSONObject)) {
            oZ7qYn("data must not be empty", Fi.AAnYcst.INVALID_PARAM);
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("sf_pref_data") : null;
        boolean zOptBoolean = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optBoolean("fire_event_flux") : false;
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i10);
                String strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("key") : null;
                Object objOpt = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.opt("value") : null;
                Boolean boolValueOf = jSONObjectOptJSONObject2 != null ? Boolean.valueOf(jSONObjectOptJSONObject2.optBoolean("isPersistent")) : null;
                String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("type") : null;
                if (strOptString == null || strOptString.length() == 0 || objOpt == null) {
                    oZ7qYn("Please pass valid Input param -> key, value", Fi.AAnYcst.INVALID_PARAM);
                } else {
                    if (strOptString2 != null) {
                        lowerCase = strOptString2.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    } else {
                        lowerCase = null;
                    }
                    arrayList.add(new SFVerticalCacheData(strOptString, ivfTYNl(objOpt, lowerCase), Intrinsics.areEqual(boolValueOf, Boolean.TRUE)));
                }
            }
        }
        rjljd6i(arrayList, zOptBoolean);
    }

    public final void rjljd6i(List list, boolean z10) throws JSONException {
        Objects.toString(list);
        try {
            SFCacheUtils.INSTANCE.updateVerticalData((List<SFVerticalCacheData>) list, z10);
            PaytmPhoenixCommonUtil.eszJ2B0a.eTQUrp(this.eszJ2B0a, new JSONObject(), this.aXYSYCVY);
        } catch (Exception e10) {
            e10.toString();
            oZ7qYn("Error in parsing data", Fi.AAnYcst.UNKNOWN_ERROR);
        }
    }

    public final void zDWsfFRp() {
        JSONObject params = this.eszJ2B0a.getParams();
        JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("data") : null;
        if (BridgeHandlerUtils.eszJ2B0a.rjljd6i(jSONObjectOptJSONObject)) {
            oZ7qYn("data must not be empty", Fi.AAnYcst.INVALID_PARAM);
            return;
        }
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("key") : null;
        if (strOptString == null || strOptString.length() == 0) {
            oZ7qYn("Please pass valid Input param -> key", Fi.AAnYcst.INVALID_PARAM);
        } else {
            eLbhX59K(strOptString);
        }
    }

    public final void zPJpxWz() {
        JSONObject params = this.eszJ2B0a.getParams();
        JSONObject jSONObjectOptJSONObject = params != null ? params.optJSONObject("data") : null;
        Objects.toString(jSONObjectOptJSONObject);
        if (BridgeHandlerUtils.eszJ2B0a.rjljd6i(jSONObjectOptJSONObject)) {
            oZ7qYn("data must not be empty", Fi.AAnYcst.INVALID_PARAM);
            return;
        }
        int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("cacheOperation") : 0;
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("items") : null;
        if (strOptString == null || strOptString.length() == 0) {
            oZ7qYn("Please pass valid Input param", Fi.AAnYcst.INVALID_PARAM);
        } else {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AAnYcst(strOptString, iOptInt, this, jSONObjectOptJSONObject, null), 3, null);
        }
    }

    public PGzD6265(H5Event event, Fi.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(rfq3aa8, YiyAhAFssd.Tmzy);
        this.eszJ2B0a = event;
        this.aXYSYCVY = rfq3aa8;
    }
}
