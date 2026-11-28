package net.one97.paytm.ups.network.model.consent;

import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lnet/one97/paytm/ups/network/model/consent/MultiConsentRequestBody;", "Ljava/util/ArrayList;", "Lnet/one97/paytm/ups/network/model/consent/Request;", "Lkotlin/collections/ArrayList;", "<init>", "()V", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MultiConsentRequestBody extends ArrayList<Request> {
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Request) {
            return contains((Request) obj);
        }
        return false;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Request) {
            return indexOf((Request) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Request) {
            return lastIndexOf((Request) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ Request remove(int i10) {
        return removeAt(i10);
    }

    public /* bridge */ Request removeAt(int i10) {
        return (Request) super.remove(i10);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(Request request) {
        return super.contains((Object) request);
    }

    public /* bridge */ int indexOf(Request request) {
        return super.indexOf((Object) request);
    }

    public /* bridge */ int lastIndexOf(Request request) {
        return super.lastIndexOf((Object) request);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Request) {
            return remove((Request) obj);
        }
        return false;
    }

    public /* bridge */ boolean remove(Request request) {
        return super.remove((Object) request);
    }
}
