.class public final Lk1/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LC/p;


# direct methods
.method public constructor <init>(Lc1/b;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, LC/p;

    const-string v1, "flutter/system"

    sget-object v2, Ll1/k;->a:Ll1/k;

    invoke-direct {v0, p1, v1, v2}, LC/p;-><init>(Ll1/f;Ljava/lang/String;Ll1/m;)V

    iput-object v0, p0, Lk1/b;->a:LC/p;

    return-void
.end method

.method public constructor <init>(Ll1/f;)V
    .locals 3

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, LC/p;

    const-string v1, "flutter/keyevent"

    sget-object v2, Ll1/k;->a:Ll1/k;

    invoke-direct {v0, p1, v1, v2}, LC/p;-><init>(Ll1/f;Ljava/lang/String;Ll1/m;)V

    iput-object v0, p0, Lk1/b;->a:LC/p;

    return-void
.end method
