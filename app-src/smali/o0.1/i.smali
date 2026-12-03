.class public abstract Lo0/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lo0/e;

.field public b:LT/I;

.field public c:LT/q;

.field public d:Lo0/g;

.field public e:J

.field public f:J

.field public g:J

.field public h:I

.field public i:I

.field public j:Ll1/n;

.field public k:J

.field public l:Z

.field public m:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lo0/e;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lo0/e;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lo0/i;->a:Lo0/e;

    .line 11
    .line 12
    new-instance v0, Ll1/n;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lo0/i;->j:Ll1/n;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public a(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lo0/i;->g:J

    .line 2
    .line 3
    return-void
.end method

.method public abstract b(Lr/o;)J
.end method

.method public abstract c(Lr/o;JLl1/n;)Z
.end method

.method public d(Z)V
    .locals 4

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Ll1/n;

    .line 6
    .line 7
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lo0/i;->j:Ll1/n;

    .line 11
    .line 12
    iput-wide v0, p0, Lo0/i;->f:J

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    iput p1, p0, Lo0/i;->h:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x1

    .line 19
    iput p1, p0, Lo0/i;->h:I

    .line 20
    .line 21
    :goto_0
    const-wide/16 v2, -0x1

    .line 22
    .line 23
    iput-wide v2, p0, Lo0/i;->e:J

    .line 24
    .line 25
    iput-wide v0, p0, Lo0/i;->g:J

    .line 26
    .line 27
    return-void
.end method
