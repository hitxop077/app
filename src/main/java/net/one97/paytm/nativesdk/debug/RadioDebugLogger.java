package net.one97.paytm.nativesdk.debug;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.widget.CompoundButton;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import androidx.core.widget.RFQ3AA8;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.paytm.nativesdk.R;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;
import z6zhp7pd.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J*\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0007J8\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J(\u0010\u001b\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J(\u0010 \u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0002J\"\u0010%\u001a\u00020\u001f2\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0002J\u0010\u0010(\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010)\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010+\u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010,\u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u001a\u0010-\u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010.\u001a\u0004\u0018\u00010#H\u0002J\u0010\u0010/\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lnet/one97/paytm/nativesdk/debug/RadioDebugLogger;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "SESSION_ID", "RUN_ID", "ATTR_NAMES", "", "sequence", "Ljava/util/concurrent/atomic/AtomicInteger;", "logInflationTheme", "", "location", "hypothesisId", "context", "Landroid/content/Context;", "log", "message", "button", "Landroid/widget/CompoundButton;", "logDrawable", "drawableRes", "", "checked", "", "logDrawableInstance", "drawable", "Landroid/graphics/drawable/Drawable;", "stateColorInfo", "Lorg/json/JSONObject;", "attrAsColorStateList", "attrName", "live", "", "withoutAccelerated", "colorStateListInfo", "list", "Landroid/content/res/ColorStateList;", "innermostBase", "contextChain", "Lorg/json/JSONArray;", "themeAttrs", "drawableInfo", "freshLoadInfo", "state", "rasterize", "hex", "color", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioDebugLogger {
    private static final String RUN_ID = "post-fix";
    private static final String SESSION_ID = "e2aa78";
    private static final String TAG = "PGRADIODBG";
    public static final RadioDebugLogger INSTANCE = new RadioDebugLogger();
    private static final List<String> ATTR_NAMES = CollectionsKt.listOf((Object[]) new String[]{"iconPrimaryStrong", "iconUniversalLight", "iconNeutralStrong"});
    private static final AtomicInteger sequence = new AtomicInteger(0);
    public static final int $stable = 8;

    private RadioDebugLogger() {
    }

    private final JSONObject attrAsColorStateList(CompoundButton button, String attrName, int[] live, int[] withoutAccelerated) throws JSONException {
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        Context context = button.getContext();
        int identifier = context.getResources().getIdentifier(attrName, "attr", context.getPackageName());
        if (identifier == 0) {
            JSONObject jSONObjectPut = new JSONObject().put("present", false).put("reason", "attr id not found");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(identifier, typedValue, true) || typedValue.resourceId == 0) {
            JSONObject jSONObjectPut2 = new JSONObject().put("present", false).put("reason", "not a resource reference");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
            return jSONObjectPut2;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(GU39Hcg.zDWsfFRp(context.getResources(), typedValue.resourceId, context.getTheme()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        JSONObject jSONObjectColorStateListInfo = colorStateListInfo((ColorStateList) objM429constructorimpl, live, withoutAccelerated);
        try {
            objM429constructorimpl2 = Result.m429constructorimpl(context.getResources().getResourceName(typedValue.resourceId));
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
        }
        String str = (String) (Result.m435isFailureimpl(objM429constructorimpl2) ? null : objM429constructorimpl2);
        if (str == null) {
            str = "?";
        }
        JSONObject jSONObjectPut3 = jSONObjectColorStateListInfo.put("resourceName", str);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
        return jSONObjectPut3;
    }

    private final JSONObject colorStateListInfo(ColorStateList list, int[] live, int[] withoutAccelerated) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (list == null) {
            JSONObject jSONObjectPut = jSONObject.put("present", false);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }
        JSONObject jSONObjectPut2 = jSONObject.put("present", true).put("isStateful", list.isStateful()).put("default", hex(list.getDefaultColor())).put("forLiveState", hex(list.getColorForState(live, list.getDefaultColor()))).put("forStateNoAccelerated", hex(list.getColorForState(withoutAccelerated, list.getDefaultColor())));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return jSONObjectPut2;
    }

    private final JSONArray contextChain(Context context) {
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; context != null && i10 < 8; i10++) {
            jSONArray.put(context.getClass().getName());
            ContextWrapper contextWrapper = context instanceof ContextWrapper ? (ContextWrapper) context : null;
            context = contextWrapper != null ? contextWrapper.getBaseContext() : null;
        }
        return jSONArray;
    }

    private final JSONObject drawableInfo(Drawable drawable) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (drawable == null) {
            jSONObject.put(Item.KEY_CLASS, JSONObject.NULL);
            return jSONObject;
        }
        jSONObject.put(Item.KEY_CLASS, drawable.getClass().getName());
        jSONObject.put("current", drawable.getCurrent().getClass().getName());
        jSONObject.put("intrinsicWidth", drawable.getIntrinsicWidth());
        jSONObject.put("intrinsicHeight", drawable.getIntrinsicHeight());
        JSONArray jSONArray = new JSONArray();
        int[] state = drawable.getState();
        Intrinsics.checkNotNullExpressionValue(state, "getState(...)");
        for (int i10 : state) {
            jSONArray.put(i10);
        }
        Unit unit = Unit.INSTANCE;
        jSONObject.put("state", jSONArray);
        jSONObject.put("selectorId", System.identityHashCode(drawable));
        jSONObject.put("selectorStateId", System.identityHashCode(drawable.getConstantState()));
        jSONObject.put("activeId", System.identityHashCode(drawable.getCurrent()));
        jSONObject.put("activeStateId", System.identityHashCode(drawable.getCurrent().getConstantState()));
        jSONObject.put("canApplyTheme", drawable.canApplyTheme());
        jSONObject.put("pixels", rasterize(drawable));
        return jSONObject;
    }

    private final JSONObject freshLoadInfo(Context context, int[] state) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            Drawable drawableIvfTYNl = GU39Hcg.ivfTYNl(context.getResources(), R.drawable.radio_drawable, context.getTheme());
            if (drawableIvfTYNl == null) {
                JSONObject jSONObjectPut = jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, "null drawable");
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                return jSONObjectPut;
            }
            if (state != null) {
                drawableIvfTYNl.setState(state);
            }
            jSONObject.put("selectorStateId", System.identityHashCode(drawableIvfTYNl.getConstantState()));
            jSONObject.put("activeStateId", System.identityHashCode(drawableIvfTYNl.getCurrent().getConstantState()));
            JSONObject jSONObjectPut2 = jSONObject.put("pixels", rasterize(drawableIvfTYNl));
            Intrinsics.checkNotNull(jSONObjectPut2);
            return jSONObjectPut2;
        } catch (Throwable th2) {
            JSONObject jSONObjectPut3 = jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, th2.toString());
            Intrinsics.checkNotNull(jSONObjectPut3);
            return jSONObjectPut3;
        }
    }

    private final String hex(int color) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%08X", Arrays.copyOf(new Object[]{Integer.valueOf(color)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return "#" + str;
    }

    private final Context innermostBase(Context context) {
        int i10 = 0;
        while (context instanceof ContextWrapper) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (contextWrapper.getBaseContext() == null || i10 >= 8) {
                break;
            }
            context = contextWrapper.getBaseContext();
            i10++;
        }
        return context;
    }

    @JvmStatic
    public static final void log(String location, String hypothesisId, String message, CompoundButton button) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(hypothesisId, "hypothesisId");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            JSONObject jSONObject = new JSONObject();
            if (button == null) {
                jSONObject.put("button", JSONObject.NULL);
            } else {
                RadioDebugLogger radioDebugLogger = INSTANCE;
                Context context = button.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                jSONObject.put("contextChain", radioDebugLogger.contextChain(context));
                jSONObject.put("uiModeNightBits", button.getContext().getResources().getConfiguration().uiMode & 48);
                jSONObject.put("isChecked", button.isChecked());
                jSONObject.put("isEnabled", button.isEnabled());
                jSONObject.put("alpha", button.getAlpha());
                jSONObject.put("visibility", button.getVisibility());
                Context context2 = button.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                jSONObject.put("themeAttrs", radioDebugLogger.themeAttrs(context2));
                Context context3 = button.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                jSONObject.put("baseThemeAttrs", radioDebugLogger.themeAttrs(radioDebugLogger.innermostBase(context3)));
                jSONObject.put("resourcesId", System.identityHashCode(button.getContext().getResources()));
                Context context4 = button.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                jSONObject.put("baseResourcesId", System.identityHashCode(radioDebugLogger.innermostBase(context4).getResources()));
                jSONObject.put("buttonDrawable", radioDebugLogger.drawableInfo(button.getButtonDrawable()));
                Context context5 = button.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                Drawable buttonDrawable = button.getButtonDrawable();
                jSONObject.put("freshLoad", radioDebugLogger.freshLoadInfo(context5, buttonDrawable != null ? buttonDrawable.getState() : null));
                jSONObject.put("stateColors", radioDebugLogger.stateColorInfo(button));
            }
            new JSONObject().put("sessionId", SESSION_ID).put("seq", sequence.incrementAndGet()).put("runId", RUN_ID).put("hypothesisId", hypothesisId).put("location", location).put("message", message).put("data", jSONObject).put("timestamp", System.currentTimeMillis()).toString();
        } catch (Throwable unused) {
        }
    }

    @JvmStatic
    public static final void logDrawable(String location, String hypothesisId, String message, Context context, int drawableRes, boolean checked) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(hypothesisId, "hypothesisId");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Drawable drawableIvfTYNl = GU39Hcg.ivfTYNl(context.getResources(), drawableRes, context.getTheme());
            if (drawableIvfTYNl != null) {
                drawableIvfTYNl.setState(checked ? new int[]{android.R.attr.state_checked} : new int[]{-16842912});
            }
            JSONObject jSONObjectPut = new JSONObject().put("checked", checked);
            RadioDebugLogger radioDebugLogger = INSTANCE;
            new JSONObject().put("sessionId", SESSION_ID).put("hypothesisId", hypothesisId).put("location", location).put("message", message).put("data", jSONObjectPut.put("themeAttrs", radioDebugLogger.themeAttrs(context)).put("buttonDrawable", radioDebugLogger.drawableInfo(drawableIvfTYNl))).put("timestamp", System.currentTimeMillis()).toString();
        } catch (Throwable unused) {
        }
    }

    @JvmStatic
    public static final void logDrawableInstance(String location, String hypothesisId, String message, Drawable drawable) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(hypothesisId, "hypothesisId");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        try {
            new JSONObject().put("sessionId", SESSION_ID).put("seq", sequence.incrementAndGet()).put("runId", RUN_ID).put("hypothesisId", hypothesisId).put("location", location).put("message", message).put("data", new JSONObject().put("buttonDrawable", INSTANCE.drawableInfo(drawable))).put("timestamp", System.currentTimeMillis()).toString();
        } catch (Throwable unused) {
        }
    }

    private final JSONObject rasterize(Drawable drawable) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, "no intrinsic size");
            return jSONObject;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Rect rect = new Rect(drawable.getBounds());
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        drawable.setBounds(rect);
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < intrinsicHeight; i10++) {
            for (int i11 = 0; i11 < intrinsicWidth; i11++) {
                int pixel = bitmapCreateBitmap.getPixel(i11, i10);
                Integer numValueOf = Integer.valueOf(pixel);
                Integer num = (Integer) map.get(Integer.valueOf(pixel));
                map.put(numValueOf, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
            }
        }
        bitmapCreateBitmap.recycle();
        jSONObject.put("distinctColors", map.size());
        JSONArray jSONArray = new JSONArray();
        Set setEntrySet = map.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : CollectionsKt.take(CollectionsKt.sortedWith(setEntrySet, new Comparator() { // from class: net.one97.paytm.nativesdk.debug.RadioDebugLogger$rasterize$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return ComparisonsKt.compareValues((Integer) ((Map.Entry) t11).getValue(), (Integer) ((Map.Entry) t10).getValue());
            }
        }), 5)) {
            JSONObject jSONObject2 = new JSONObject();
            RadioDebugLogger radioDebugLogger = INSTANCE;
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            JSONObject jSONObjectPut = jSONObject2.put("argb", radioDebugLogger.hex(((Number) key).intValue()));
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            jSONArray.put(jSONObjectPut.put("count", ((Number) value).intValue()));
        }
        jSONObject.put("topColors", jSONArray);
        return jSONObject;
    }

    private final JSONObject stateColorInfo(CompoundButton button) throws JSONException {
        Drawable current;
        ColorFilter colorFilter;
        ColorFilter colorFilter2;
        Drawable current2;
        JSONObject jSONObject = new JSONObject();
        int[] drawableState = button.getDrawableState();
        if (drawableState == null) {
            drawableState = new int[0];
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 : drawableState) {
            if (i10 != 16843547) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        int[] intArray = CollectionsKt.toIntArray(arrayList);
        JSONArray jSONArray = new JSONArray();
        for (int i11 : drawableState) {
            jSONArray.put(i11);
        }
        Unit unit = Unit.INSTANCE;
        jSONObject.put("liveState", jSONArray);
        jSONObject.put("isAttachedToWindow", button.isAttachedToWindow());
        jSONObject.put("isHardwareAccelerated", button.isHardwareAccelerated());
        Drawable buttonDrawable = button.getButtonDrawable();
        String name = SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        jSONObject.put("selectorClass", buttonDrawable != null ? buttonDrawable.getClass().getName() : SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        jSONObject.put("childClass", (buttonDrawable == null || (current2 = buttonDrawable.getCurrent()) == null) ? SFMiYa.ORDER_SUMMARY_STATUS_NULL : current2.getClass().getName());
        jSONObject.put("selectorColorFilter", (buttonDrawable == null || (colorFilter2 = buttonDrawable.getColorFilter()) == null) ? SFMiYa.ORDER_SUMMARY_STATUS_NULL : colorFilter2.getClass().getName());
        if (buttonDrawable != null && (current = buttonDrawable.getCurrent()) != null && (colorFilter = current.getColorFilter()) != null) {
            name = colorFilter.getClass().getName();
        }
        jSONObject.put("childColorFilter", name);
        jSONObject.put("supportButtonTint", colorStateListInfo(RFQ3AA8.aXYSYCVY(button), drawableState, intArray));
        for (String str : CollectionsKt.listOf((Object[]) new String[]{"iconPrimaryStrong", "iconUniversalLight"})) {
            jSONObject.put(str, attrAsColorStateList(button, str, drawableState, intArray));
        }
        return jSONObject;
    }

    private final JSONObject themeAttrs(Context context) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : ATTR_NAMES) {
            JSONObject jSONObject2 = new JSONObject();
            int identifier = context.getResources().getIdentifier(str, "attr", context.getPackageName());
            jSONObject2.put("attrId", "0x" + Integer.toHexString(identifier));
            if (identifier == 0) {
                jSONObject2.put("resolved", false);
                jSONObject2.put("reason", "attr id not found");
            } else {
                TypedValue typedValue = new TypedValue();
                boolean zResolveAttribute = context.getTheme().resolveAttribute(identifier, typedValue, true);
                jSONObject2.put("resolved", zResolveAttribute);
                jSONObject2.put("type", typedValue.type);
                jSONObject2.put("resourceId", "0x" + Integer.toHexString(typedValue.resourceId));
                jSONObject2.put("argb", hex(typedValue.data));
                if (zResolveAttribute && typedValue.resourceId != 0) {
                    jSONObject2.put("colorFromRes", hex(context.getResources().getColor(typedValue.resourceId, context.getTheme())));
                }
            }
            jSONObject.put(str, jSONObject2);
        }
        return jSONObject;
    }

    @JvmStatic
    public static final void logInflationTheme(String location, String hypothesisId, Context context) {
        String str = YXAkFhvmrjl.QWDxsrCHwFkOo;
        Intrinsics.checkNotNullParameter(location, str);
        Intrinsics.checkNotNullParameter(hypothesisId, "hypothesisId");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            JSONObject jSONObject = new JSONObject();
            RadioDebugLogger radioDebugLogger = INSTANCE;
            new JSONObject().put("sessionId", SESSION_ID).put("seq", sequence.incrementAndGet()).put("runId", RUN_ID).put("hypothesisId", hypothesisId).put(str, location).put("message", "inflation site theme").put("data", jSONObject.put("contextChain", radioDebugLogger.contextChain(context)).put("themeAttrs", radioDebugLogger.themeAttrs(context))).put("timestamp", System.currentTimeMillis()).toString();
        } catch (Throwable unused) {
        }
    }
}
