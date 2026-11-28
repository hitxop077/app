package Db;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class HicDZW {
    public static final JsonElement aXYSYCVY(AliKj1I aliKj1I, String key, String str) {
        Intrinsics.checkNotNullParameter(aliKj1I, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return aliKj1I.aXYSYCVY(key, JQAVH.eLbhX59K(str));
    }

    public static final JsonElement eLbhX59K(AliKj1I aliKj1I, String key, Function1 builderAction) {
        Intrinsics.checkNotNullParameter(aliKj1I, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        builderAction.invoke(rfq3aa8);
        return aliKj1I.aXYSYCVY(key, rfq3aa8.aXYSYCVY());
    }

    public static final boolean eszJ2B0a(RFQ3AA8 rfq3aa8, Function1 builderAction) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<this>");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        AliKj1I aliKj1I = new AliKj1I();
        builderAction.invoke(aliKj1I);
        return rfq3aa8.eszJ2B0a(aliKj1I.eszJ2B0a());
    }
}
