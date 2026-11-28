package p269io.ktor.client.plugins.api;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import p269io.ktor.client.RFQ3AA8;
import p499qa.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w {
    public final RFQ3AA8 aXYSYCVY;
    public final Object eLbhX59K;
    public final MY3jR eszJ2B0a;
    public Function0 ivfTYNl;
    public final List zDWsfFRp;

    public LNd998w(MY3jR key, RFQ3AA8 client, Object pluginConfig) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(pluginConfig, "pluginConfig");
        this.eszJ2B0a = key;
        this.aXYSYCVY = client;
        this.eLbhX59K = pluginConfig;
        this.zDWsfFRp = new ArrayList();
        this.ivfTYNl = new Function0() { // from class: io.ktor.client.plugins.api.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.dUI84();
            }
        };
    }

    public static final Unit dUI84() {
        return Unit.INSTANCE;
    }

    public final RFQ3AA8 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final List eLbhX59K() {
        return this.zDWsfFRp;
    }

    public final Object ivfTYNl() {
        return this.eLbhX59K;
    }

    public final void oZ7qYn(Function5 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        osx7Pl0E(SFMiYa.eszJ2B0a, block);
    }

    public final void osx7Pl0E(MY3jR hook, Object obj) {
        Intrinsics.checkNotNullParameter(hook, "hook");
        this.zDWsfFRp.add(new JQAVH(hook, obj));
    }

    public final Function0 zDWsfFRp() {
        return this.ivfTYNl;
    }
}
