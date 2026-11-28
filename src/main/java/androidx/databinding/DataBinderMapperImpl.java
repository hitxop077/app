package androidx.databinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends MergedDataBinderMapper {
    public DataBinderMapperImpl() {
        addMapper(new net.one97.paytm.DataBinderMapperImpl());
        addMapper("net.one97.paytm.dynamic.module.movie");
        addMapper("com.paytm.dynamic.flight");
        addMapper("net.one97.paytm.ml_parser");
        addMapper("net.one97.paytm.dynamic.module.calling");
    }
}
