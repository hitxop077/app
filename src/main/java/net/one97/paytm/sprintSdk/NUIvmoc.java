package net.one97.paytm.sprintSdk;

import En.SfResponseData;
import com.paytm.sprint.sdk.network.SprintDocumentType;
import com.paytm.sprint.sdk.network.SprintResponseContext;
import com.paytm.sprint.sdk.network.SprintResponseInterceptor;
import com.paytm.sprint.sdk.network.SprintResponseSource;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class NUIvmoc implements SprintResponseInterceptor {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final int zDWsfFRp = 8;
    public final boolean aXYSYCVY;
    public final List eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public NUIvmoc(List domains, boolean z10) {
        Intrinsics.checkNotNullParameter(domains, "domains");
        this.eszJ2B0a = domains;
        this.aXYSYCVY = z10;
    }

    @Override // com.paytm.sprint.sdk.network.SprintResponseInterceptor
    public boolean appliesTo(SprintResponseContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(context.getExtras().get("sf_sanitize"), "true")) {
            return true;
        }
        String dataUrl = context.getDataUrl();
        if (dataUrl == null && (dataUrl = context.getLayoutUrl()) == null) {
            return false;
        }
        List list = this.eszJ2B0a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (StringsKt.contains((CharSequence) dataUrl, (CharSequence) it2.next(), true)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.paytm.sprint.sdk.network.SprintResponseInterceptor
    public JsonElement intercept(JsonElement document, SprintResponseContext context) {
        Intrinsics.checkNotNullParameter(document, "document");
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getDocumentType() == SprintDocumentType.DATA) {
            try {
                En.SFMiYa sFMiYa = En.SFMiYa.eszJ2B0a;
                SfResponseData sfResponseDataRjljd6i = sFMiYa.rjljd6i(document.toString());
                SprintResponseSource source = context.getSource();
                SprintResponseSource sprintResponseSource = SprintResponseSource.CACHE;
                String strEszJ2B0a = Fn.W7Cnq5.eszJ2B0a(Fn.GU39Hcg.jAM6dcNA(new Fn.GU39Hcg(null, null, Fn.LNd998w.osx7Pl0E.aXYSYCVY(), 3, null), sfResponseDataRjljd6i, new En.VI3TfJlk(source == sprintResponseSource, context.getSource() == sprintResponseSource ? 2 : 1, 0, null, false, null, null, false, null, false, null, 2044, null), null, 4, null));
                if (this.aXYSYCVY) {
                    SprintResponseSource source2 = context.getSource();
                    context.getTitle();
                    String str = context.getExtras().get("sf_sanitize");
                    Objects.toString(source2);
                    Objects.toString(str);
                }
                return sFMiYa.jAM6dcNA().oZ7qYn(strEszJ2B0a);
            } catch (Exception e10) {
                if (this.aXYSYCVY) {
                    SprintResponseSource source3 = context.getSource();
                    e10.getMessage();
                    Objects.toString(source3);
                }
            }
        }
        return document;
    }
}
