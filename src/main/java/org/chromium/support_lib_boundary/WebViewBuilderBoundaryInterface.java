package org.chromium.support_lib_boundary;

import android.content.Context;
import android.webkit.WebView;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public interface WebViewBuilderBoundaryInterface {

    /* JADX INFO: compiled from: Obfuscated */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Baseline {
        public static final int DEFAULT = 0;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class Config implements Consumer<BiConsumer<Integer, Object>> {
        public String profileName;
        public boolean restrictJavascriptInterface;
        public int baseline = 0;
        public List eszJ2B0a = new ArrayList();
        public Map aXYSYCVY = new LinkedHashMap();
        public List eLbhX59K = new ArrayList();

        public void addJavascriptInterface(Object obj, String str, List<String> list) {
            if (!this.aXYSYCVY.containsKey(str)) {
                this.eszJ2B0a.add(obj);
                this.aXYSYCVY.put(str, Boolean.TRUE);
                this.eLbhX59K.add(list);
            } else {
                throw new IllegalArgumentException("A duplicate JavaScript interface was provided for \"" + str + "\"");
            }
        }

        @Override // java.util.function.Consumer
        public void accept(BiConsumer<Integer, Object> biConsumer) {
            biConsumer.accept(0, Integer.valueOf(this.baseline));
            biConsumer.accept(2, Boolean.valueOf(this.restrictJavascriptInterface));
            biConsumer.accept(1, new Object[]{this.eszJ2B0a, new ArrayList(this.aXYSYCVY.keySet()), this.eLbhX59K});
            if (this.profileName != null) {
                biConsumer.accept(3, this.profileName);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Target({ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ConfigField {
        public static final int BASELINE = 0;
        public static final int JAVASCRIPT_INTERFACE = 1;
        public static final int PROFILE_NAME = 3;
        public static final int RESTRICT_JAVASCRIPT_INTERFACE = 2;
    }

    void applyTo(WebView webView, Consumer<BiConsumer<Integer, Object>> consumer);

    WebView build(Context context, Consumer<BiConsumer<Integer, Object>> consumer);
}
