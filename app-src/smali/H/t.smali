.class public final LH/t;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LH/z;

.field public final b:LH/g;

.field public c:Ljava/lang/String;

.field public final synthetic d:LH/v;


# direct methods
.method public constructor <init>(LH/v;LH/z;ILL/b0;LH/d;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH/t;->d:LH/v;

    .line 5
    .line 6
    iput-object p2, p0, LH/t;->a:LH/z;

    .line 7
    .line 8
    new-instance v3, LE/w;

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-direct {v3, p0, v0}, LE/w;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    new-instance v0, LH/g;

    .line 15
    .line 16
    new-instance v4, LC/d;

    .line 17
    .line 18
    const/4 v1, 0x6

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-direct {v4, p1, p4, v1, v2}, LC/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 21
    .line 22
    .line 23
    move-object v2, p2

    .line 24
    move v1, p3

    .line 25
    move-object v5, p5

    .line 26
    invoke-direct/range {v0 .. v5}, LH/g;-><init>(ILH/z;LE/w;LC/d;LH/d;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, LH/t;->b:LH/g;

    .line 30
    .line 31
    return-void
.end method
