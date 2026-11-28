package com.paytm.sprint.sdk.sdui.actions;

import com.paytm.sprint.sdk.sdui.state.DataSource;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0003J#\u0010\u001a\u001a\u00020\n2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b \u0010!J+\u0010\"\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e2\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e¢\u0006\u0004\b\"\u0010#J'\u0010$\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e0\u000e¢\u0006\u0004\b$\u0010\u001dR(\u0010&\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R+\u0010)\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000e0(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020-0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010'R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020-0(8\u0006¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,R.\u00102\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u000601018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/actions/DefaultStateProvider;", "Lcom/paytm/sprint/sdk/sdui/actions/StateProvider;", "<init>", "()V", "", "key", "", "getValue", "(Ljava/lang/String;)Ljava/lang/Object;", "value", "", "setValue", "(Ljava/lang/String;Ljava/lang/Object;)V", "formId", "", "getFormData", "(Ljava/lang/String;)Ljava/util/Map;", "resetForm", "(Ljava/lang/String;)V", "fieldId", "setFormValue", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getFormValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "clear", "values", "setAll", "(Ljava/util/Map;)V", "getAll", "()Ljava/util/Map;", "Lcom/paytm/sprint/sdk/sdui/state/DataSource;", "source", "setValueFromSource", "(Lcom/paytm/sprint/sdk/sdui/state/DataSource;Ljava/lang/String;Ljava/lang/Object;)V", "setAllFromSource", "(Lcom/paytm/sprint/sdk/sdui/state/DataSource;Ljava/util/Map;)V", "getAllForms", "Lkotlinx/coroutines/flow/ItX6BnZf;", "_state", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lkotlinx/coroutines/flow/CWlPQz9u;", "stateFlow", "Lkotlinx/coroutines/flow/CWlPQz9u;", "getStateFlow", "()Lkotlinx/coroutines/flow/CWlPQz9u;", "", "_stateVersion", "stateVersion", "getStateVersion", "", "forms", "Ljava/util/Map;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefaultStateProvider implements StateProvider {
    public static final int $stable = 8;
    private final kotlinx.coroutines.flow.ItX6BnZf _state;
    private final kotlinx.coroutines.flow.ItX6BnZf _stateVersion;
    private final Map<String, Map<String, Object>> forms;
    private final CWlPQz9u stateFlow;
    private final CWlPQz9u stateVersion;

    public DefaultStateProvider() {
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(MapsKt.emptyMap());
        this._state = itX6BnZfEszJ2B0a;
        this.stateFlow = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(0L);
        this._stateVersion = itX6BnZfEszJ2B0a2;
        this.stateVersion = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a2);
        this.forms = new LinkedHashMap();
    }

    public final void clear() {
        Object value;
        this._state.setValue(MapsKt.emptyMap());
        this.forms.clear();
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this._stateVersion;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, Long.valueOf(((Number) value).longValue() + 1)));
    }

    public final Map<String, Object> getAll() {
        return (Map) this._state.getValue();
    }

    public final Map<String, Map<String, Object>> getAllForms() {
        Map<String, Map<String, Object>> map = this.forms;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        Iterator<T> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            linkedHashMap.put(entry.getKey(), MapsKt.toMap((Map) entry.getValue()));
        }
        return linkedHashMap;
    }

    @Override // com.paytm.sprint.sdk.sdui.actions.StateProvider
    public Map<String, Object> getFormData(String formId) {
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(formId, "formId");
        Map<String, Object> map2 = this.forms.get(formId);
        return (map2 == null || (map = MapsKt.toMap(map2)) == null) ? MapsKt.emptyMap() : map;
    }

    public final Object getFormValue(String formId, String fieldId) {
        Intrinsics.checkNotNullParameter(formId, "formId");
        Intrinsics.checkNotNullParameter(fieldId, "fieldId");
        Map<String, Object> map = this.forms.get(formId);
        if (map != null) {
            return map.get(fieldId);
        }
        return null;
    }

    public final CWlPQz9u getStateFlow() {
        return this.stateFlow;
    }

    public final CWlPQz9u getStateVersion() {
        return this.stateVersion;
    }

    @Override // com.paytm.sprint.sdk.sdui.actions.StateProvider
    public Object getValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Map) this._state.getValue()).get(key);
    }

    @Override // com.paytm.sprint.sdk.sdui.actions.StateProvider
    public void resetForm(String formId) {
        Intrinsics.checkNotNullParameter(formId, "formId");
        Map<String, Object> map = this.forms.get(formId);
        if (map != null) {
            map.clear();
        }
    }

    public final void setAll(Map<String, ? extends Object> values) {
        Object value;
        Object value2;
        Intrinsics.checkNotNullParameter(values, "values");
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this._state;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, MapsKt.plus((Map) value, values)));
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf2 = this._stateVersion;
        do {
            value2 = itX6BnZf2.getValue();
        } while (!itX6BnZf2.compareAndSet(value2, Long.valueOf(((Number) value2).longValue() + 1)));
    }

    public final void setAllFromSource(DataSource source, Map<String, ? extends Object> values) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(values, "values");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(values.size()));
        Iterator<T> it2 = values.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            linkedHashMap.put(source.getPrefix() + "." + entry.getKey(), entry.getValue());
        }
        setAll(linkedHashMap);
    }

    public final void setFormValue(String formId, String fieldId, Object value) {
        Intrinsics.checkNotNullParameter(formId, "formId");
        Intrinsics.checkNotNullParameter(fieldId, "fieldId");
        Map<String, Map<String, Object>> map = this.forms;
        Map<String, Object> linkedHashMap = map.get(formId);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
            map.put(formId, linkedHashMap);
        }
        linkedHashMap.put(fieldId, value);
    }

    @Override // com.paytm.sprint.sdk.sdui.actions.StateProvider
    public void setValue(String key, Object value) {
        Object value2;
        Object value3;
        Intrinsics.checkNotNullParameter(key, "key");
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this._state;
        do {
            value2 = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value2, MapsKt.plus((Map) value2, TuplesKt.to(key, value))));
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf2 = this._stateVersion;
        do {
            value3 = itX6BnZf2.getValue();
        } while (!itX6BnZf2.compareAndSet(value3, Long.valueOf(((Number) value3).longValue() + 1)));
    }

    public final void setValueFromSource(DataSource source, String key, Object value) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(key, "key");
        setValue(source.getPrefix() + "." + key, value);
    }
}
