###### Class s0.a (s0.a)
.class public final Ls0/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[I

.field public static final b:[I


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    const/4 v0, 0x3

    new-array v0, v0, [I

    fill-array-data v0, :array_12

    sput-object v0, Ls0/a;->a:[I

    const/4 v0, 0x2

    new-array v0, v0, [I

    fill-array-data v0, :array_1c

    sput-object v0, Ls0/a;->b:[I

    return-void

    nop

    :array_12
    .array-data 4
        0x1010003
        0x10100d0
        0x10100d1
    .end array-data

    :array_1c
    .array-data 4
        0x1010003
        0x10100d1
    .end array-data
.end method
