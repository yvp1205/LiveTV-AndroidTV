.class public final Lk1/n;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LC/p;

.field public final b:LC/p;


# direct methods
.method public constructor <init>(Lc1/b;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LC/p;

    .line 5
    .line 6
    const/4 v1, 0x7

    .line 7
    invoke-direct {v0, v1}, LC/p;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lk1/n;->a:LC/p;

    .line 11
    .line 12
    new-instance v0, LC/p;

    .line 13
    .line 14
    const-string v1, "flutter/settings"

    .line 15
    .line 16
    sget-object v2, Ll1/k;->a:Ll1/k;

    .line 17
    .line 18
    invoke-direct {v0, p1, v1, v2}, LC/p;-><init>(Ll1/f;Ljava/lang/String;Ll1/m;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lk1/n;->b:LC/p;

    .line 22
    .line 23
    return-void
.end method
