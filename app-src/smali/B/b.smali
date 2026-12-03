.class public final LB/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f:LT/s;


# instance fields
.field public final a:LT/o;

.field public final b:Lo/n;

.field public final c:Lr/t;

.field public final d:Lq0/j;

.field public final e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LT/s;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LB/b;->f:LT/s;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(LT/o;Lo/n;Lr/t;Lq0/j;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB/b;->a:LT/o;

    .line 5
    .line 6
    iput-object p2, p0, LB/b;->b:Lo/n;

    .line 7
    .line 8
    iput-object p3, p0, LB/b;->c:Lr/t;

    .line 9
    .line 10
    iput-object p4, p0, LB/b;->d:Lq0/j;

    .line 11
    .line 12
    iput-boolean p5, p0, LB/b;->e:Z

    .line 13
    .line 14
    return-void
.end method
