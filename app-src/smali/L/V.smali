.class public final LL/V;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL/B;


# instance fields
.field public final a:Lt/g;

.field public final b:LE/w;

.field public final c:LA/c;

.field public final d:LB/k;

.field public final e:I


# direct methods
.method public constructor <init>(Lt/g;LT/m;)V
    .locals 3

    .line 1
    new-instance v0, LE/w;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, p2, v1}, LE/w;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    new-instance p2, LA/c;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {p2, v1}, LA/c;-><init>(I)V

    .line 11
    .line 12
    .line 13
    new-instance v1, LB/k;

    .line 14
    .line 15
    const/16 v2, 0xd

    .line 16
    .line 17
    invoke-direct {v1, v2}, LB/k;-><init>(I)V

    .line 18
    .line 19
    .line 20
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LL/V;->a:Lt/g;

    .line 24
    .line 25
    iput-object v0, p0, LL/V;->b:LE/w;

    .line 26
    .line 27
    iput-object p2, p0, LL/V;->c:LA/c;

    .line 28
    .line 29
    iput-object v1, p0, LL/V;->d:LB/k;

    .line 30
    .line 31
    const/high16 p1, 0x100000

    .line 32
    .line 33
    iput p1, p0, LL/V;->e:I

    .line 34
    .line 35
    return-void
.end method


# virtual methods
.method public final c(Lo/w;)LL/a;
    .locals 9

    .line 1
    iget-object v0, p1, Lo/w;->b:Lo/t;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v1, LL/W;

    .line 7
    .line 8
    iget-object v0, p0, LL/V;->c:LA/c;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LA/c;->y(Lo/w;)LA/j;

    .line 11
    .line 12
    .line 13
    move-result-object v5

    .line 14
    iget v7, p0, LL/V;->e:I

    .line 15
    .line 16
    const/4 v8, 0x0

    .line 17
    iget-object v3, p0, LL/V;->a:Lt/g;

    .line 18
    .line 19
    iget-object v4, p0, LL/V;->b:LE/w;

    .line 20
    .line 21
    iget-object v6, p0, LL/V;->d:LB/k;

    .line 22
    .line 23
    move-object v2, p1

    .line 24
    invoke-direct/range {v1 .. v8}, LL/W;-><init>(Lo/w;Lt/g;LE/w;LA/j;LB/k;IZ)V

    .line 25
    .line 26
    .line 27
    return-object v1
.end method
