package io.github.vishalmysore.clicalling;


import com.t4a.processor.OpenAiActionProcessor;
import lombok.extern.slf4j.Slf4j;
import java.util.Scanner;

/**
 * A simple CLI Agent demonstration.
 * 
 * An agent is simply a program that uses an LLM to select and execute tools.
 * Those tools can be APIs, MCP servers, or CLI commands.
 * 
 * In this project, tools are Shell/CLI scripts loaded from tools4ai
 * shell_actions.yaml configuration.
 */
@Slf4j
public class CliAgentDemo {

    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("🤖 CLI Tool Calling Agent - Tools4AI Shell Actions Demo");
        System.out.println("==========================================================");
        System.out.println("Type your intent (or 'exit' to quit).");
        System.out.println("Examples:");
        System.out.println(" - Show overdue invoices");
        System.out.println(" - Onboard new employee Sarah Lee in Engineering");
        System.out.println(" - Add a new lead John Smith from Acme Corp");
        System.out.println(" - Generate summary report for Q1");
        System.out.println("----------------------------------------------------------\n");

        // The AI action processor handles the Thought -> Action -> Observation loop
        OpenAiActionProcessor processor = new OpenAiActionProcessor();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("User > ");
            String prompt = scanner.nextLine();

            if (prompt == null || prompt.trim().isEmpty()) {
                continue;
            }

            if ("exit".equalsIgnoreCase(prompt.trim()) || "quit".equalsIgnoreCase(prompt.trim())) {
                System.out.println("Exiting agent...");
                break;
            }

            try {
                System.out.println("\n[Agent] Reasoning about intent...");
                System.out.println("[Agent] Selecting the best CLI tool to execute...");

                // processSingleAction parses the prompt, finds the matching shell script in
                // shell_actions.yaml,
                // executes it as a CLI command, and returns the shell output
                Object result = processor.processSingleAction(prompt);

                System.out.println("\n[Agent] Final result from execution:");
                System.out.println(result);
                System.out.println("----------------------------------------------------------\n");

            } catch (Exception e) {
                log.error("Error executing CLI agent action: ", e);
                System.out.println("Sorry, I encountered an error trying to run the CLI tool.");
            }
        }

        scanner.close();
    }
}
