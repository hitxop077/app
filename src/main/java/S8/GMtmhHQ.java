package S8;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.provider.FetchValuesForKeysProvider;
import net.one97.paytm.phoenix.provider.FetchValuesForKeysProviderCallback;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GMtmhHQ implements FetchValuesForKeysProvider, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f452a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ECK8f.AAnYcst {
        public final /* synthetic */ FetchValuesForKeysProviderCallback eszJ2B0a;

        public MY3jR(FetchValuesForKeysProviderCallback fetchValuesForKeysProviderCallback) {
            this.eszJ2B0a = fetchValuesForKeysProviderCallback;
        }

        @Override // S8.ECK8f.AAnYcst
        public void onResult(Object obj) {
            FetchValuesForKeysProviderCallback fetchValuesForKeysProviderCallback = this.eszJ2B0a;
            if (fetchValuesForKeysProviderCallback != null) {
                fetchValuesForKeysProviderCallback.onResult(obj);
            }
        }
    }

    public GMtmhHQ(String verticalName) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        this.f452a = verticalName;
    }

    @Override // net.one97.paytm.phoenix.provider.FetchValuesForKeysProvider
    public void provideValuesForKeys(String key, FetchValuesForKeysProviderCallback fetchValuesForKeysProviderCallback) {
        Intrinsics.checkNotNullParameter(key, "key");
        ECK8f.eszJ2B0a.eszJ2B0a(this.f452a, key, new MY3jR(fetchValuesForKeysProviderCallback));
    }
}
