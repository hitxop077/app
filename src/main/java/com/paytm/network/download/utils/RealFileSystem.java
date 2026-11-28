package com.paytm.network.download.utils;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/paytm/network/download/utils/RealFileSystem;", "Lcom/paytm/network/download/utils/FileSystem;", "<init>", "()V", "existsAndItsAFile", "", "path", "", SFConstants.DELETE_ITEM, "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RealFileSystem implements FileSystem {
    @Override // com.paytm.network.download.utils.FileSystem
    public boolean delete(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new File(path).delete();
    }

    @Override // com.paytm.network.download.utils.FileSystem
    public boolean existsAndItsAFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        return file.exists() && file.isFile();
    }
}
