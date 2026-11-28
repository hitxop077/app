package p317ka;

import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import p269io.ktor.client.engine.GU39Hcg;
import p269io.ktor.client.engine.HicDZW;
import p409na.RkdvoZ;
import p409na.TPlO3;
import p409na.U080F;
import p469pa.RFQ3AA8;
import p499qa.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd {
    public final RkdvoZ aXYSYCVY;
    public final Set dUI84;
    public final U080F eLbhX59K;
    public final TPlO3 eszJ2B0a;
    public final IDClkQ0 ivfTYNl;
    public final AAnYcst osx7Pl0E;
    public final RFQ3AA8 zDWsfFRp;

    public N1vNRFSd(TPlO3 url, RkdvoZ method, U080F headers, RFQ3AA8 body, IDClkQ0 executionContext, AAnYcst attributes) {
        Set setKeySet;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(executionContext, "executionContext");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.eszJ2B0a = url;
        this.aXYSYCVY = method;
        this.eLbhX59K = headers;
        this.zDWsfFRp = body;
        this.ivfTYNl = executionContext;
        this.osx7Pl0E = attributes;
        Map map = (Map) attributes.osx7Pl0E(HicDZW.eszJ2B0a());
        this.dUI84 = (map == null || (setKeySet = map.keySet()) == null) ? SetsKt.emptySet() : setKeySet;
    }

    public final RFQ3AA8 aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final Set dUI84() {
        return this.dUI84;
    }

    public final Object eLbhX59K(GU39Hcg key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = (Map) this.osx7Pl0E.osx7Pl0E(HicDZW.eszJ2B0a());
        if (map != null) {
            return map.get(key);
        }
        return null;
    }

    public final AAnYcst eszJ2B0a() {
        return this.osx7Pl0E;
    }

    public final U080F ivfTYNl() {
        return this.eLbhX59K;
    }

    public final TPlO3 oZ7qYn() {
        return this.eszJ2B0a;
    }

    public final RkdvoZ osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "HttpRequestData(url=" + this.eszJ2B0a + ", method=" + this.aXYSYCVY + ')';
    }

    public final IDClkQ0 zDWsfFRp() {
        return this.ivfTYNl;
    }
}
