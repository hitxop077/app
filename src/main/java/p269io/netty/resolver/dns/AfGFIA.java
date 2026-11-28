package p269io.netty.resolver.dns;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AfGFIA implements ItX6BnZf {
    public final ItX6BnZf[] eszJ2B0a;

    public AfGFIA(List list) {
        this.eszJ2B0a = (ItX6BnZf[]) list.toArray(new ItX6BnZf[0]);
    }

    @Override // p269io.netty.resolver.dns.ItX6BnZf
    public AliKj1I eszJ2B0a(String str) {
        for (ItX6BnZf itX6BnZf : this.eszJ2B0a) {
            AliKj1I aliKj1IEszJ2B0a = itX6BnZf.eszJ2B0a(str);
            if (aliKj1IEszJ2B0a != null) {
                return aliKj1IEszJ2B0a;
            }
        }
        return null;
    }
}
