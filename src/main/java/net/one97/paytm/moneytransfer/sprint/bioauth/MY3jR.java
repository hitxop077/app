package net.one97.paytm.moneytransfer.sprint.bioauth;

import com.paytm.sprint.sdk.BottomSheetDismissPolicyKt;
import com.paytm.sprint.sdk.RefreshPolicy;
import com.paytm.sprint.sdk.SprintModel;
import com.paytm.sprint.sdk.sdui.actions.DataConfig;
import com.paytm.sprint.sdk.sdui.actions.LayoutConfig;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final Map dUI84() {
        return MapsKt.plus(MapsKt.plus(rjljd6i(), zPJpxWz()), oZ7qYn());
    }

    public final SprintModel eLbhX59K(String sheetSlot) {
        Intrinsics.checkNotNullParameter(sheetSlot, "sheetSlot");
        return osx7Pl0E(p168ff.MY3jR.INLINE, sheetSlot, "mt_bio_activation_inline_layout", "mt_bio_activation_inline_data", "Inline flow", uYRSwDm());
    }

    public final Map eszJ2B0a(p168ff.MY3jR sheetVariant, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(sheetVariant, "sheetVariant");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("awaiting_secured_banner", "true");
        if (sheetVariant == p168ff.MY3jR.CHECK_BALANCE) {
            if (str != null && !StringsKt.isBlank(str)) {
                mapCreateMapBuilder.put("mpin", str);
            }
            if (str2 != null && !StringsKt.isBlank(str2)) {
                mapCreateMapBuilder.put(p524r4.HicDZW.KEY_ACC_REF_ID, str2);
            }
            if (str3 != null && !StringsKt.isBlank(str3)) {
                mapCreateMapBuilder.put("requestId", str3);
            }
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    public final SprintModel ivfTYNl(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map map, RefreshPolicy refreshPolicy) {
        return new SprintModel(new LayoutConfig(str2, (String) null, str4, str6, (Map) null, 18, (DefaultConstructorMarker) null), new DataConfig(str3, null, str5, str7, null, 0 == true ? 1 : 0, 50, null), str8, MapsKt.plus(map, MapsKt.mapOf(TuplesKt.to("sheet_slot", str))), null, null, "bs", null, refreshPolicy, SFConstants.STATIC_COMBO_52_RATIO_WIDTH, null);
    }

    public final Map oZ7qYn() {
        return MapsKt.mapOf(TuplesKt.to("mt_bio_activation_check_balance_layout", "sprint/bio_activation_check_balance_flow.layout.json"), TuplesKt.to("mt_bio_activation_check_balance_data", "sprint/bio_activation_check_balance_flow.data.json"), TuplesKt.to("mt_bio_activation_check_balance_layout_light", "sprint/bio_activation_check_balance_flow.layout.json"), TuplesKt.to("mt_bio_activation_check_balance_layout_dark", "sprint/bio_activation_check_balance_flow.layout.json"), TuplesKt.to("mt_bio_activation_check_balance_data_light", "sprint/bio_activation_check_balance_flow.data.json"), TuplesKt.to("mt_bio_activation_check_balance_data_dark", "sprint/bio_activation_check_balance_flow.data.json"));
    }

    public final SprintModel osx7Pl0E(p168ff.MY3jR mY3jR, String str, String str2, String str3, String str4, Map map) {
        LksRT6 lksRT6Osx7Pl0E = H8UuVVi.eszJ2B0a.osx7Pl0E(mY3jR);
        lksRT6Osx7Pl0E.eLbhX59K();
        lksRT6Osx7Pl0E.zDWsfFRp();
        lksRT6Osx7Pl0E.eszJ2B0a();
        lksRT6Osx7Pl0E.aXYSYCVY();
        Objects.toString(mY3jR);
        return ivfTYNl(str, lksRT6Osx7Pl0E.zDWsfFRp(), lksRT6Osx7Pl0E.aXYSYCVY(), lksRT6Osx7Pl0E.eLbhX59K(), lksRT6Osx7Pl0E.eszJ2B0a(), str2, str3, str4, map, RefreshPolicy.DEFAULT);
    }

    public final Map q1ORKN() {
        return qLLw0g("mt_bioauth_check_balance", "0.45");
    }

    public final Map qLLw0g(String str, String str2) {
        return MapsKt.mapOf(TuplesKt.to("screen", str), TuplesKt.to(BottomSheetDismissPolicyKt.SHEET_HEIGHT_EXTRA_KEY, "wrap_content"), TuplesKt.to("sheet_loading_height", str2), TuplesKt.to("sheet_corner_radius", "24"), TuplesKt.to("sheet_transparent_background", "true"), TuplesKt.to(BottomSheetDismissPolicyKt.SHEET_SKIP_HALF_EXPANDED_EXTRA_KEY, "true"), TuplesKt.to("sheet_draggable", "true"));
    }

    public final Map rjljd6i() {
        return MapsKt.mapOf(TuplesKt.to("mt_bio_activation_dark_layout", "sprint/bio_activation_dark_flow.layout.json"), TuplesKt.to("mt_bio_activation_dark_data", "sprint/bio_activation_dark_flow.data.json"), TuplesKt.to("mt_bio_activation_dark_layout_light", "sprint/bio_activation_dark_flow.layout.json"), TuplesKt.to("mt_bio_activation_dark_layout_dark", "sprint/bio_activation_dark_flow.layout.json"), TuplesKt.to("mt_bio_activation_dark_data_light", "sprint/bio_activation_dark_flow.data.json"), TuplesKt.to("mt_bio_activation_dark_data_dark", "sprint/bio_activation_dark_flow.data.json"));
    }

    public final Map uTIfLNK0() {
        return qLLw0g("mt_bioauth_dark", "0.45");
    }

    public final Map uYRSwDm() {
        return qLLw0g("mt_bioauth_inline", "0.45");
    }

    public final Map zPJpxWz() {
        return MapsKt.mapOf(TuplesKt.to("mt_bio_activation_inline_layout", "sprint/bio_activation_inline_flow.layout.json"), TuplesKt.to("mt_bio_activation_inline_data", "sprint/bio_activation_inline_flow.data.json"), TuplesKt.to("mt_bio_activation_inline_layout_light", "sprint/bio_activation_inline_flow.layout.json"), TuplesKt.to("mt_bio_activation_inline_layout_dark", "sprint/bio_activation_inline_flow.layout.json"), TuplesKt.to("mt_bio_activation_inline_data_light", "sprint/bio_activation_inline_flow.data.json"), TuplesKt.to("mt_bio_activation_inline_data_dark", "sprint/bio_activation_inline_flow.data.json"));
    }

    public final SprintModel aXYSYCVY(String sheetSlot) {
        Intrinsics.checkNotNullParameter(sheetSlot, "sheetSlot");
        return osx7Pl0E(p168ff.MY3jR.CHECK_BALANCE, sheetSlot, AKXHYEfN.HYcURFA, "mt_bio_activation_check_balance_data", "Check balance sheet", q1ORKN());
    }

    public final SprintModel zDWsfFRp(String sheetSlot) {
        Intrinsics.checkNotNullParameter(sheetSlot, "sheetSlot");
        return osx7Pl0E(p168ff.MY3jR.DARK_PATTERN, sheetSlot, "mt_bio_activation_dark_layout", pdEt.cIPqMjiUALC, "Dark flow", uTIfLNK0());
    }
}
