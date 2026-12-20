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
                *{box-sizing:border-box}
                body{margin:0;font-family:Inter,Arial,sans-serif;color:#eef4ff;background:
                radial-gradient(circle at 15% 10%,#164e63 0,transparent 34%),
                radial-gradient(circle at 88% 18%,#581c87 0,transparent 36%),
                linear-gradient(135deg,#020617,#0f172a 55%,#111827);min-height:100vh}
                .wrap{max-width:1120px;margin:auto;padding:42px 22px 54px}
                .top{display:flex;justify-content:space-between;align-items:center;gap:16px;margin-bottom:42px}
                .brand{font-weight:800;letter-spacing:.04em}.brand span{color:#5eead4}
                .live{display:flex;align-items:center;gap:9px;padding:9px 14px;border:1px solid #134e4a;
                border-radius:999px;background:#042f2e;color:#99f6e4;font-size:14px;font-weight:700}
                .dot{width:10px;height:10px;border-radius:50%;background:#2dd4bf;box-shadow:0 0 0 0 #2dd4bf88;animation:pulse 1.8s infinite}
                @keyframes pulse{70%{box-shadow:0 0 0 10px transparent}100%{box-shadow:0 0 0 0 transparent}}
                .hero{padding:48px;border:1px solid #ffffff24;border-radius:30px;background:#0f172acc;
                box-shadow:0 30px 90px #0009;backdrop-filter:blur(14px)}
                .eyebrow{color:#93c5fd;font-weight:800;letter-spacing:.16em;text-transform:uppercase;font-size:13px}
                h1{font-size:clamp(42px,7vw,76px);line-height:1.02;margin:16px 0;background:linear-gradient(90deg,#5eead4,#60a5fa,#c084fc);
                -webkit-background-clip:text;background-clip:text;color:transparent}
                .lead{max-width:780px;color:#cbd5e1;font-size:19px;line-height:1.75}
                .actions{display:flex;flex-wrap:wrap;gap:14px;margin-top:30px}
                .btn{text-decoration:none;font-weight:800;padding:14px 20px;border-radius:14px}
                .primary{background:linear-gradient(90deg,#14b8a6,#2563eb);color:white}
                .secondary{border:1px solid #475569;color:#e2e8f0;background:#ffffff0d}
                .pipeline{display:grid;grid-template-columns:repeat(6,1fr);gap:12px;margin-top:34px}
                .step{padding:18px 12px;text-align:center;border:1px solid #ffffff1f;border-radius:18px;background:#ffffff0a}
                .icon{font-size:28px;margin-bottom:9px}.step b{display:block;font-size:14px}.step small{color:#94a3b8}
                .cards{display:grid;grid-template-columns:repeat(3,1fr);gap:16px;margin-top:18px}
                .card{padding:24px;border:1px solid #ffffff1f;border-radius:22px;background:#0f172ab8}
                .card small{color:#94a3b8;text-transform:uppercase;letter-spacing:.12em;font-weight:800}
                .card h2{margin:10px 0 6px;font-size:24px}.card p{margin:0;color:#cbd5e1;line-height:1.6}
                footer{display:flex;justify-content:space-between;flex-wrap:wrap;gap:12px;color:#94a3b8;margin-top:26px;font-size:14px}
                @media(max-width:820px){.pipeline{grid-template-columns:repeat(2,1fr)}.cards{grid-template-columns:1fr}.hero{padding:30px 22px}.top{align-items:flex-start;flex-direction:column}}
                </style>
                </head>
                <body>
                <div class="wrap">
                  <header class="top">
                    <div class="brand">UMESH <span>KUMBHARKAR</span> · AWS Cloud &amp; DevOps</div>
                    <div class="live"><span class="dot"></span> Application is running</div>
                  </header>

                  <main class="hero">
                    <div class="eyebrow">End-to-End CI/CD Project</div>
                    <h1>Jenkins CI/CD<br>DemoApp</h1>
                    <p class="lead">This Spring Boot application is built with Maven, analysed by SonarQube,
                    packaged with Docker, pushed to Docker Hub, and deployed on Kubernetes.</p>
                    <div class="actions">
                      <a class="btn primary" href="https://github.com/umeshkumbharkar11/jenkins-demo-project">View GitHub Project</a>
                      <a class="btn secondary" href="/health">Check Health</a>
                    </div>

                    <section class="pipeline">
                      <div class="step"><div class="icon">◉</div><b>GitHub</b><small>Source Code</small></div>
                      <div class="step"><div class="icon">⚙</div><b>Jenkins</b><small>Automation</small></div>
                      <div class="step"><div class="icon">⬢</div><b>Maven</b><small>Build</small></div>
                      <div class="step"><div class="icon">◎</div><b>SonarQube</b><small>Code Quality</small></div>
                      <div class="step"><div class="icon">▣</div><b>Docker</b><small>Container</small></div>
                      <div class="step"><div class="icon">☸</div><b>Kubernetes</b><small>Deployment</small></div>
                    </section>
                  </main>

                  <section class="cards">
                    <article class="card"><small>Status</small><h2>Running</h2><p>Live on Kubernetes through NodePort 30080.</p></article>
                    <article class="card"><small>Docker Image</small><h2>demoapp:latest</h2><p>umeshkumbharkar/demoapp:latest</p></article>
                    <article class="card"><small>Pipeline</small><h2>Automated</h2><p>Checkout, build, analysis, push and deploy in Jenkins.</p></article>
                  </section>

                  <footer><span>Built by Umesh Kumbharkar</span><span>GitHub → Jenkins → Maven → SonarQube → Docker Hub → Kubernetes</span></footer>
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
