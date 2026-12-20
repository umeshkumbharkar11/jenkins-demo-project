package com.example.demoapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class DemoAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoAppApplication.class, args);
    }

    @RestController
    static class HomeController {
        @GetMapping("/")
        public String home() {
            return """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1">
                <title>Jenkins CI/CD DemoApp | Umesh Kumbharkar</title>
                <style>
                *{box-sizing:border-box}html{scroll-behavior:smooth}
                body{margin:0;font-family:Inter,Arial,sans-serif;color:#f1f5f9;background:#020617;overflow-x:hidden}
                body:before{content:"";position:fixed;inset:0;background:
                radial-gradient(circle at 12% 8%,#0e7490aa,transparent 34%),
                radial-gradient(circle at 88% 12%,#7e22ce99,transparent 36%),
                radial-gradient(circle at 55% 105%,#0f766e88,transparent 42%),
                linear-gradient(180deg,#020617,#0f172a 58%,#020617);z-index:-2}
                body:after{content:"";position:fixed;inset:0;background-image:linear-gradient(#ffffff08 1px,transparent 1px),linear-gradient(90deg,#ffffff08 1px,transparent 1px);background-size:54px 54px;mask-image:linear-gradient(#000,transparent 78%);z-index:-1}
                .wrap{max-width:1180px;margin:auto;padding:28px 22px 48px}
                nav{display:flex;justify-content:space-between;align-items:center;gap:18px;padding:14px 16px;border:1px solid #ffffff1c;border-radius:20px;background:#0f172ab8;backdrop-filter:blur(16px)}
                .brand{display:flex;align-items:center;gap:12px;font-weight:900;letter-spacing:.03em}
                .logo{width:42px;height:42px;display:grid;place-items:center;border-radius:13px;background:linear-gradient(135deg,#2dd4bf,#2563eb,#9333ea);box-shadow:0 12px 32px #2563eb55}
                .brand small{display:block;color:#94a3b8;font-weight:700;margin-top:2px}
                .links{display:flex;align-items:center;gap:22px}.links a{color:#cbd5e1;text-decoration:none;font-weight:700}
                .live{display:flex;align-items:center;gap:8px;color:#99f6e4;background:#042f2e;border:1px solid #115e59;padding:9px 13px;border-radius:999px;font-size:13px;font-weight:900}
                .dot{width:9px;height:9px;border-radius:50%;background:#2dd4bf;animation:pulse 1.7s infinite}
                @keyframes pulse{70%{box-shadow:0 0 0 9px transparent}100%{box-shadow:0 0 0 0 transparent}}
                .hero{display:grid;grid-template-columns:1.12fr .88fr;gap:34px;align-items:center;padding:72px 0 54px;animation:rise .8s ease both}
                @keyframes rise{from{opacity:0;transform:translateY(22px)}to{opacity:1;transform:none}}
                .eyebrow{display:inline-flex;padding:9px 13px;border:1px solid #155e75;border-radius:999px;background:#083344;color:#67e8f9;font-size:12px;font-weight:900;letter-spacing:.16em}
                h1{font-size:clamp(48px,7.4vw,86px);line-height:.98;letter-spacing:-.045em;margin:24px 0}
                h1 span{background:linear-gradient(90deg,#5eead4,#38bdf8,#a78bfa,#f472b6);-webkit-background-clip:text;background-clip:text;color:transparent}
                .lead{font-size:19px;line-height:1.78;color:#cbd5e1;max-width:680px}
                .actions{display:flex;flex-wrap:wrap;gap:14px;margin-top:32px}
                .btn{text-decoration:none;font-weight:900;padding:15px 21px;border-radius:15px;transition:.25s}
                .btn:hover{transform:translateY(-3px)}
                .primary{color:#fff;background:linear-gradient(90deg,#0d9488,#2563eb,#7c3aed);box-shadow:0 18px 42px #2563eb55}
                .secondary{color:#e2e8f0;border:1px solid #475569;background:#ffffff0d}
                .metrics{display:grid;grid-template-columns:repeat(3,1fr);gap:12px;margin-top:38px;max-width:640px}
                .metric{padding:18px;border-left:3px solid #2dd4bf;background:#ffffff08;border-radius:0 16px 16px 0}
                .metric b{font-size:27px;display:block}.metric span{color:#94a3b8;font-size:13px;font-weight:700}
                .panel{border:1px solid #ffffff24;border-radius:28px;background:linear-gradient(160deg,#111c33f2,#0b1224f2);box-shadow:0 36px 100px #000b;overflow:hidden;transform:rotate(1deg)}
                .panel-head{display:flex;justify-content:space-between;align-items:center;padding:18px 20px;border-bottom:1px solid #ffffff18;background:#ffffff08}
                .dots{display:flex;gap:7px}.dots i{width:11px;height:11px;border-radius:50%;background:#fb7185}.dots i:nth-child(2){background:#fbbf24}.dots i:nth-child(3){background:#34d399}
                .panel-body{padding:24px}.status{display:flex;justify-content:space-between;align-items:center;padding:18px;border-radius:18px;background:#052e2b;border:1px solid #115e59}
                .status b{font-size:21px}.status span{color:#99f6e4;font-weight:900}
                .checks{margin-top:18px;display:grid;gap:11px}
                .check{display:flex;justify-content:space-between;gap:14px;padding:14px 16px;border:1px solid #ffffff16;border-radius:15px;background:#ffffff07}
                .check b:before{content:"✓";color:#34d399;margin-right:10px}.check span{color:#94a3b8;font-size:13px;font-weight:800}
                .image{margin-top:18px;padding:16px;border-radius:15px;background:#020617;color:#93c5fd;font-family:Consolas,monospace;font-size:13px;overflow-wrap:anywhere}
                section{margin-top:54px}.section-title{font-size:34px;letter-spacing:-.03em;margin:0 0 10px}.section-sub{color:#94a3b8;line-height:1.7;margin:0 0 24px}
                .pipeline{display:grid;grid-template-columns:repeat(6,1fr);gap:12px}
                .step{position:relative;padding:24px 15px;border:1px solid #ffffff1d;border-radius:21px;background:linear-gradient(165deg,#ffffff10,#ffffff05);min-height:168px}
                .num{color:#5eead4;font-weight:900;font-size:13px;letter-spacing:.14em}.icon{font-size:34px;margin:18px 0 12px}.step h3{margin:0 0 7px;font-size:17px}.step p{margin:0;color:#94a3b8;font-size:13px;line-height:1.55}
                .cards{display:grid;grid-template-columns:repeat(3,1fr);gap:16px}
                .card{padding:27px;border:1px solid #ffffff1d;border-radius:24px;background:#0f172ac9}
                .card .tag{color:#67e8f9;font-size:12px;font-weight:900;letter-spacing:.14em}.card h3{font-size:23px;margin:13px 0 9px}.card p{color:#cbd5e1;line-height:1.7;margin:0}
                .stack{display:flex;flex-wrap:wrap;gap:10px}.pill{padding:11px 15px;border:1px solid #334155;border-radius:999px;background:#0f172a;color:#dbeafe;font-weight:800}
                footer{margin-top:58px;padding-top:24px;border-top:1px solid #ffffff18;display:flex;justify-content:space-between;flex-wrap:wrap;gap:12px;color:#94a3b8}
                @media(max-width:900px){.hero{grid-template-columns:1fr;padding-top:44px}.pipeline{grid-template-columns:repeat(2,1fr)}.cards{grid-template-columns:1fr}.links a{display:none}.panel{transform:none}}
                @media(max-width:520px){.pipeline{grid-template-columns:1fr}.metrics{grid-template-columns:1fr}.wrap{padding:16px 14px 36px}nav{align-items:flex-start}.live{white-space:nowrap}}
                </style>
                </head>
                <body>
                <div class="wrap">
                <nav>
                  <div class="brand"><div class="logo">UK</div><div>UMESH KUMBHARKAR<small>AWS Cloud &amp; DevOps Engineer</small></div></div>
                  <div class="links"><a href="#pipeline">Pipeline</a><a href="#deployment">Deployment</a><a href="https://github.com/umeshkumbharkar11/jenkins-demo-project">GitHub</a><span class="live"><span class="dot"></span>LIVE</span></div>
                </nav>

                <main class="hero">
                  <div>
                    <span class="eyebrow">END-TO-END CI/CD · KUBERNETES DEPLOYMENT</span>
                    <h1>Code to Cloud.<br><span>Fully Automated.</span></h1>
                    <p class="lead">A production-style DevOps pipeline that checks out source code, builds with Maven,
                    verifies quality with SonarQube, packages a Docker image, publishes it to Docker Hub,
                    and deploys it on Kubernetes.</p>
                    <div class="actions">
                      <a class="btn primary" href="https://github.com/umeshkumbharkar11/jenkins-demo-project">View Source Code →</a>
                      <a class="btn secondary" href="/health">Health Check</a>
                    </div>
                    <div class="metrics">
                      <div class="metric"><b>06</b><span>Pipeline Stages</span></div>
                      <div class="metric"><b>30080</b><span>Kubernetes NodePort</span></div>
                      <div class="metric"><b>k3s</b><span>Live Cluster</span></div>
                    </div>
                  </div>

                  <aside class="panel" id="deployment">
                    <div class="panel-head"><div class="dots"><i></i><i></i><i></i></div><b>Deployment Status</b><span class="live"><span class="dot"></span>RUNNING</span></div>
                    <div class="panel-body">
                      <div class="status"><div><small>APPLICATION</small><br><b>Jenkins DemoApp</b></div><span>● Healthy</span></div>
                      <div class="checks">
                        <div class="check"><b>Git Checkout</b><span>COMPLETED</span></div>
                        <div class="check"><b>Maven Build</b><span>COMPLETED</span></div>
                        <div class="check"><b>SonarQube Analysis</b><span>PASSED</span></div>
                        <div class="check"><b>Docker Image Push</b><span>COMPLETED</span></div>
                        <div class="check"><b>Kubernetes Deploy</b><span>RUNNING</span></div>
                      </div>
                      <div class="image">umeshkumbharkar/demoapp:latest<br>Service: demoapp-service · Port 30080 → 8080</div>
                    </div>
                  </aside>
                </main>

                <section id="pipeline">
                  <h2 class="section-title">One Pipeline. Six Powerful Stages.</h2>
                  <p class="section-sub">Every push can move through the same repeatable delivery process — from source code to a live Kubernetes workload.</p>
                  <div class="pipeline">
                    <article class="step"><div class="num">01</div><div class="icon">◉</div><h3>GitHub</h3><p>Source code checkout from the main branch.</p></article>
                    <article class="step"><div class="num">02</div><div class="icon">⚙</div><h3>Jenkins</h3><p>Pipeline automation and orchestration.</p></article>
                    <article class="step"><div class="num">03</div><div class="icon">⬢</div><h3>Maven</h3><p>Compile, test and package the Spring Boot JAR.</p></article>
                    <article class="step"><div class="num">04</div><div class="icon">◎</div><h3>SonarQube</h3><p>Static analysis for code quality and issues.</p></article>
                    <article class="step"><div class="num">05</div><div class="icon">▣</div><h3>Docker</h3><p>Build and publish the container image.</p></article>
                    <article class="step"><div class="num">06</div><div class="icon">☸</div><h3>Kubernetes</h3><p>Deploy and expose the app on NodePort 30080.</p></article>
                  </div>
                </section>

                <section>
                  <h2 class="section-title">Built Like a Real DevOps Project</h2>
                  <p class="section-sub">Not just a web page — this output proves the complete delivery chain is working.</p>
                  <div class="cards">
                    <article class="card"><span class="tag">AUTOMATION</span><h3>Repeatable Delivery</h3><p>Jenkins runs checkout, build, analysis, image publishing and deployment in one controlled pipeline.</p></article>
                    <article class="card"><span class="tag">QUALITY</span><h3>Checked Before Release</h3><p>SonarQube scans the Java source before the Docker image is created and deployed.</p></article>
                    <article class="card"><span class="tag">CLOUD NATIVE</span><h3>Container to Cluster</h3><p>Docker packages the application and Kubernetes keeps the workload running behind a NodePort service.</p></article>
                  </div>
                </section>

                <section>
                  <h2 class="section-title">Technology Stack</h2>
                  <div class="stack"><span class="pill">AWS EC2</span><span class="pill">Linux</span><span class="pill">Git &amp; GitHub</span><span class="pill">Jenkins</span><span class="pill">Java 21</span><span class="pill">Spring Boot</span><span class="pill">Maven</span><span class="pill">SonarQube</span><span class="pill">Docker</span><span class="pill">Docker Hub</span><span class="pill">Kubernetes · k3s</span></div>
                </section>

                <footer><span><b>Umesh Kumbharkar</b> · AWS Cloud &amp; DevOps</span><span>GitHub → Jenkins → Maven → SonarQube → Docker Hub → Kubernetes</span></footer>
                </div>
                </body>
                </html>
                """;
        }

        @GetMapping("/health")
        public String health() {
            return "OK";
        }
    }
}
