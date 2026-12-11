using System.Text;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Navigation;
using System.Windows.Shapes;
using System.Linq;

namespace Parejas
{
    /// <summary>
    /// Interaction logic for MainWindow.xaml
    /// </summary>
    public partial class MainWindow : Window
    {
        Button? selectedCard1;
        Button? selectedCard2;
        bool blockedClick = false;

        public MainWindow()
        {
            List<string> deck;
            InitializeComponent();
            deck = GenerateDeckAndShuffle();
            LoadPokemonImages(deck);
        }

        private void Window_SizeChanged(object sender, SizeChangedEventArgs e)
        {
            cardGrid.Columns = e.NewSize.Width >= 700 ? 6 : e.NewSize.Width >= 400 ? 4 : 2;
        }

        private List<string> GenerateDeckAndShuffle()
        {
            Random rnd = new Random();
            var deck = new List<string> { "pikachu", "bulbasaur", "squirtle", "charmander", "pidgey", "mew" };
            deck = Enumerable.Repeat(deck, 2).SelectMany(x => x).ToList();
            deck = deck.OrderBy(x => rnd.Next()).ToList();
            return deck;
        }

        private void LoadPokemonImages(List<string> shuffledDeck)
        {
            for (int i = 0; i < shuffledDeck.Count; i++)
            { 
                Button card = (Button)cardGrid.Children[i];
                card.Tag = shuffledDeck[i];

                Grid inner = (Grid)card.Content;
                Image front = (Image)inner.Children[0];
                front.Source = new BitmapImage(new Uri($"/res/img/{shuffledDeck[i]}.jpg", UriKind.Relative));
            }
        }

        async private void Card_Click(object sender, RoutedEventArgs e)
        {
            if (!blockedClick)
            {
                Button card = (Button)e.Source;

                Grid buttonGrid = (Grid)card.Content;
                Image back = (Image)buttonGrid.Children[1];
                AlternateVisibility(back);
                
                if (selectedCard1 == null)
                {
                    selectedCard1 = card;
                    selectedCard1.IsEnabled = false;

                }
                else if (selectedCard2 == null) 
                {
                    selectedCard2 = card;
                    selectedCard2.IsEnabled = false;
                }

                if (selectedCard1 != null && selectedCard2 != null)
                {
                    blockedClick = true;
                    await Task.Delay(1500);

                    if ((!selectedCard1.Tag.Equals(selectedCard2.Tag)))
                    {
                        AlternateVisibility(selectedCard1, selectedCard2);

                        selectedCard1.IsEnabled = true;
                        selectedCard2.IsEnabled = true;

                        selectedCard1 = null;
                        selectedCard2 = null;
                        
                        blockedClick = false;
                    }
                    else if ((selectedCard1.Tag.Equals(selectedCard2.Tag)))
                    {
                        selectedCard1.IsEnabled = false;
                        selectedCard2.IsEnabled = false;

                        selectedCard1 = null;
                        selectedCard2 = null;

                        blockedClick = false;
                    }
                }

            }
        }

        private void AlternateVisibility(Image back)
        {
            back.Visibility = back.Visibility == Visibility.Visible ? Visibility.Collapsed : Visibility.Visible;
        }

        private void AlternateVisibility(Button card1, Button card2)
        {
            Grid buttonGrid = (Grid)card1.Content;
            Image back = (Image)buttonGrid.Children[1];
            AlternateVisibility(back);

            Grid buttonGrid2 = (Grid)card2.Content;
            Image back2 = (Image)buttonGrid2.Children[1];
            AlternateVisibility(back2);
        }
    }
}