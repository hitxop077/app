package p090cr;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import kotlin.io.path.PGzD6265;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class GMtmhHQ extends Jg4Z0Io9 {
    public final Long gA0EO(FileTime fileTime) {
        Long lValueOf = Long.valueOf(fileTime.toMillis());
        if (lValueOf.longValue() != 0) {
            return lValueOf;
        }
        return null;
    }

    public final Lx1jI jdF33N(Path nioPath) {
        Intrinsics.checkNotNullParameter(nioPath, "nioPath");
        try {
            BasicFileAttributes attributes = Files.readAttributes(nioPath, (Class<BasicFileAttributes>) PGzD6265.eszJ2B0a(), LinkOption.NOFOLLOW_LINKS);
            Path symbolicLink = attributes.isSymbolicLink() ? Files.readSymbolicLink(nioPath) : null;
            boolean zIsRegularFile = attributes.isRegularFile();
            boolean zIsDirectory = attributes.isDirectory();
            UjGBKKw ujGBKKwOsx7Pl0E = symbolicLink != null ? UjGBKKw.MY3jR.osx7Pl0E(UjGBKKw.vo5p9AUA, symbolicLink, false, 1, null) : null;
            Long lValueOf = Long.valueOf(attributes.size());
            FileTime fileTimeCreationTime = attributes.creationTime();
            Long lGA0EO = fileTimeCreationTime != null ? gA0EO(fileTimeCreationTime) : null;
            FileTime fileTimeLastModifiedTime = attributes.lastModifiedTime();
            Long lGA0EO2 = fileTimeLastModifiedTime != null ? gA0EO(fileTimeLastModifiedTime) : null;
            FileTime fileTimeLastAccessTime = attributes.lastAccessTime();
            return new Lx1jI(zIsRegularFile, zIsDirectory, ujGBKKwOsx7Pl0E, lValueOf, lGA0EO, lGA0EO2, fileTimeLastAccessTime != null ? gA0EO(fileTimeLastAccessTime) : null, null, 128, null);
        } catch (NoSuchFileException | FileSystemException unused) {
            return null;
        }
    }

    @Override // p090cr.Jg4Z0Io9, p090cr.Bv3FS
    public void osx7Pl0E(UjGBKKw source, UjGBKKw target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        try {
            Files.move(source.rtsRj(), target.rtsRj(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (UnsupportedOperationException unused) {
            throw new IOException("atomic move not supported");
        } catch (NoSuchFileException e10) {
            throw new FileNotFoundException(e10.getMessage());
        }
    }

    @Override // p090cr.Jg4Z0Io9, p090cr.Bv3FS
    public Lx1jI rJCQt16(UjGBKKw path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return jdF33N(path.rtsRj());
    }

    @Override // p090cr.Jg4Z0Io9
    public String toString() {
        return "NioSystemFileSystem";
    }
}
