.class public final LK1/G;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK1/H;


# instance fields
.field public final j:LK1/U;


# direct methods
.method public constructor <init>(LK1/U;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK1/G;->j:LK1/U;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final h()LK1/U;
    .locals 1

    .line 1
    iget-object v0, p0, LK1/G;->j:LK1/U;

    .line 2
    .line 3
    return-object v0
.end method
