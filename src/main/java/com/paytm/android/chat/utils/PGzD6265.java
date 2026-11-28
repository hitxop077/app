package com.paytm.android.chat.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.math.BigDecimal;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class PGzD6265 {
    public static final Bundle aXYSYCVY(String staticH5Parameters) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(staticH5Parameters, "staticH5Parameters");
        Bundle bundle = new Bundle();
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject(staticH5Parameters);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if (objOpt instanceof Boolean) {
                    bundle.putBoolean(next, ((Boolean) objOpt).booleanValue());
                } else if (objOpt instanceof Byte) {
                    bundle.putByte(next, ((Number) objOpt).byteValue());
                } else if (objOpt instanceof Character) {
                    bundle.putChar(next, ((Character) objOpt).charValue());
                } else if (objOpt instanceof Short) {
                    bundle.putShort(next, ((Number) objOpt).shortValue());
                } else if (objOpt instanceof Integer) {
                    bundle.putInt(next, ((Number) objOpt).intValue());
                } else if (objOpt instanceof Long) {
                    bundle.putLong(next, ((Number) objOpt).longValue());
                } else if (objOpt instanceof Float) {
                    bundle.putFloat(next, ((Number) objOpt).floatValue());
                } else if (objOpt instanceof Double) {
                    bundle.putDouble(next, ((Number) objOpt).doubleValue());
                } else if (objOpt instanceof BigDecimal) {
                    bundle.putDouble(next, ((BigDecimal) objOpt).doubleValue());
                } else if (objOpt instanceof String) {
                    bundle.putString(next, (String) objOpt);
                } else if (objOpt instanceof CharSequence) {
                    bundle.putCharSequence(next, (CharSequence) objOpt);
                } else if (objOpt instanceof JSONArray) {
                    bundle.putString(next, ((JSONArray) objOpt).toString());
                } else if (objOpt instanceof JSONObject) {
                    bundle.putString(next, ((JSONObject) objOpt).toString());
                }
            }
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m436isSuccessimpl(objM429constructorimpl)) {
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            thM432exceptionOrNullimpl.getMessage();
        }
        return bundle;
    }

    public static final Intent eszJ2B0a(Intent intent, Context context) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        return intent;
    }
}
