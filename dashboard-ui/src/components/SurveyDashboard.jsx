import { useEffect, useState } from 'react';
import apiClient from '../api/AxiosConfig';

function SurveyDashboard() {
  const [surveys, setSurveys] = useState([]);

  useEffect(() => {
    const fetchSurveys = async () => {
      try {
        const response = await apiClient.get('/surveys');
        setSurveys(response.data);
      } catch (error) {
        console.error("Error fetching survey data:", error);
      }
    };

    fetchSurveys();
  }, []);

  return (
    <div style={{ padding: '20px' }}>
      <h2>Market Survey Results</h2>
      <table border="1" cellPadding="10" style={{ borderCollapse: 'collapse', width: '100%', textAlign: 'left' }}>
        <thead style={{ backgroundColor: '#f4f4f4' }}>
          <tr>
            <th>Product Name</th>
            <th>Market Score</th>
          </tr>
        </thead>
        <tbody>
          {surveys.map((survey, index) => (
            // Using index as a fallback key just in case survey.id is also undefined
            <tr key={survey.id || index}>
              <td>{survey.ProductName}</td>
              <td>{survey.MarketScore}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default SurveyDashboard;